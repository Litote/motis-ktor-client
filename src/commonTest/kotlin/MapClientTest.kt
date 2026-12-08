import kotlinx.coroutines.test.runTest
import org.litote.motis.client.client.MapClient
import org.litote.motis.client.model.Mode
import kotlin.test.Test
import kotlin.test.assertEquals

class MapClientTest {
    @Test
    fun stopsSendsModesAsCommaSeparatedValues() =
        runTest {
            val transitous = MockTransitous { respondJson("[]") }

            MapClient(transitous.configuration)
                .stops(
                    min = "48.84,2.36",
                    max = "48.85,2.38",
                    modes = listOf(Mode.REGIONAL_RAIL, Mode.HIGHSPEED_RAIL),
                )

            val request = transitous.lastRequest
            assertEquals("/api/v6/map/stops", request.url.encodedPath)
            assertEquals(listOf("REGIONAL_RAIL,HIGHSPEED_RAIL"), request.url.parameters.getAll("modes"))
        }
}
