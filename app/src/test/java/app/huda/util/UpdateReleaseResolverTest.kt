package app.huda.util

import app.huda.data.model.GithubAsset
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class UpdateReleaseResolverTest {

    @Test
    fun semverComparison_detectsNewerVersion() {
        assertTrue(UpdateReleaseResolver.isNewerVersion("1.3.1", "1.3.0"))
        assertFalse(UpdateReleaseResolver.isNewerVersion("1.3.0", "1.3.0"))
        assertFalse(UpdateReleaseResolver.isNewerVersion("1.2.9", "1.3.0"))
    }

    @Test
    fun checksumResolver_prefersDigestField() {
        val asset = GithubAsset(
            name = "Huda App.apk",
            browser_download_url = "https://example.com/app.apk",
            size = 123,
            digest = "sha256:abc123"
        )

        assertEquals("abc123", UpdateReleaseResolver.resolveChecksum(asset, ""))
    }

    @Test
    fun sha256Hash_matchesExpectedLength() {
        val file = File.createTempFile("huda", ".txt")
        file.writeText("huda-test")

        try {
            val hash = UpdateReleaseResolver.sha256(file)
            assertEquals(64, hash.length)
        } finally {
            file.delete()
        }
    }
}
