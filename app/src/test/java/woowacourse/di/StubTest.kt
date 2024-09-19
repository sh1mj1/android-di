package woowacourse.di

import androidx.appcompat.app.AppCompatActivity
import com.example.sh1mj1.DefaultInjectedSingletonContainer2
import com.example.sh1mj1.DiModule
import com.example.sh1mj1.Inject2
import com.example.sh1mj1.Provide
import com.example.sh1mj1.Qualifier2
import io.kotest.matchers.types.shouldBeInstanceOf
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import woowacourse.di.StubRepo.InMemoryRepo
import woowacourse.di.StubRepo.RoomRepo
import woowacourse.shopping.Sh1mj1Application

// reserved

// custom
@Qualifier2
annotation class InMemoryStub

@Qualifier2
annotation class RoomStub

interface StubDao {
    class RoomDao : StubDao
}

@DiModule
class StubDbModule {
    @Provide
    fun stubDao(): StubDao = StubDao.RoomDao()
}

interface StubRepo {
    fun get1(): String

    class InMemoryRepo : StubRepo {
        override fun get1(): String = "InMemory1"
    }

    class RoomRepo(
        private val stubDao: StubDao,
    ) : StubRepo {
        override fun get1(): String = "Room1"
    }
}

@DiModule
class StubRepoModule {
    @InMemoryStub
    @Provide
    fun inMemoryRepo(): StubRepo = InMemoryRepo()

    @RoomStub
    @Provide
    fun roomRepo(stubDao: StubDao): StubRepo = RoomRepo(stubDao)
}

class StubActivity : AppCompatActivity() {
    @Inject2
    @InMemoryStub
    lateinit var inMemoryRepo: StubRepo

    @Inject2
    @RoomStub
    lateinit var roomRepo: StubRepo
}

@RunWith(RobolectricTestRunner::class)
@Config(application = Sh1mj1Application::class)
class StubTest {
    @org.junit.Test
    fun `자동으로 모듈들을 컨테이너에 넣기`() {
        // given
        val container = DefaultInjectedSingletonContainer2.INSTANCE

        // when
        val stubRoomDao =
            container.find(
                clazz = StubDao::class,
            )
        stubRoomDao.shouldBeInstanceOf<StubDao.RoomDao>()

        println("stubRoomDao succeed")

        val inMemoryRepo =
            container.find(
                clazz = StubRepo::class,
                qualifier = InMemoryStub(),
            )
        inMemoryRepo.shouldBeInstanceOf<InMemoryRepo>()

        val roomRepo =
            container.find(
                clazz = StubRepo::class,
                qualifier = RoomStub(),
            )
        roomRepo.shouldBeInstanceOf<RoomRepo>()
    }
}
