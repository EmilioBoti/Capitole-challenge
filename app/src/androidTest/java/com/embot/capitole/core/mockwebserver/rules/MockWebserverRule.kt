package com.embot.capitole.core.mockwebserver.rules

import okhttp3.mockwebserver.MockWebServer
import org.junit.rules.TestWatcher
import org.junit.runner.Description

class MockWebserverRule: TestWatcher() {

    val server: MockWebServer = MockWebServer()

    override fun starting(description: Description?) {
        super.starting(description)
        server.start(8080)
    }

    override fun finished(description: Description?) {
        server.shutdown()
        super.finished(description)
    }

}
