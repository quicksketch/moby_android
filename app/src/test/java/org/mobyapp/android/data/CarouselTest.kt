package org.mobyapp.android.data

import org.junit.Assert.assertEquals
import org.junit.Test

class CarouselTest {

    private fun media(width: Int? = null, height: Int? = null, thumbnail: Thumbnail? = null) =
        Media(id = 1, status = "attached", filename = "f", mimeType = "image/jpeg", size = 1, width = width, height = height, url = "u", thumbnail = thumbnail)

    private val landscape = media(1600, 1200)
    private val portrait = media(1080, 1920)

    @Test
    fun takesTheFirstItemsShape() {
        assertEquals(4f / 3f, listOf(landscape, portrait).carouselAspectRatio, 0.001f)
    }

    @Test
    fun limitsTallAndWideItems() {
        assertEquals(0.8f, listOf(portrait, landscape).carouselAspectRatio, 0.001f)
        assertEquals(1.91f, listOf(media(4000, 1000)).carouselAspectRatio, 0.001f)
    }

    @Test
    fun usesTheThumbnailsShapeWhenTheItemsIsntKnown() {
        assertEquals(4f / 3f, listOf(media(thumbnail = Thumbnail("t", 480, 360))).carouselAspectRatio, 0.001f)
    }

    @Test
    fun isSquareWithoutAKnownShape() {
        assertEquals(1f, listOf(media(), landscape).carouselAspectRatio, 0f)
        assertEquals(1f, emptyList<Media>().carouselAspectRatio, 0f)
    }
}
