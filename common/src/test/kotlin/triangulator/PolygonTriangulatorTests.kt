package triangulator

import com.cave.library.vector.vec2.vec
import com.mechanica.engine.geometry.triangulation.polygon.GrahamScanTriangulator
import org.junit.Test
import kotlin.test.assertEquals

class PolygonTriangulatorTests {
    @Test
    fun translationPreservesWindingAndTriangulation() {
        for (y in listOf(4.0, 0.0)) {
            val vertices = arrayOf(
                vec(0.0, y), vec(2.0, y), vec(3.0, y + 2), vec(1.0, y + 2)
            )
            for (ccw in listOf(true, false)) {
                val path = if (ccw) vertices else vertices.reversedArray()
                val polygon = GrahamScanTriangulator(path)
                polygon.triangulate()
                assertEquals(6, polygon.indexCount)
                assertEquals(ccw, polygon.ccw)
                assertEquals(if (ccw) -8.0 else 8.0, polygon.area)
            }
        }
    }
}
