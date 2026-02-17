package id.ac.itera.nim123140142.tugas2.composeapp

import kotlinx.coroutines.flow.take
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class BeritaViewModelTest {

    @Test
    fun testArusBerita() = runTest {
        val vm = BeritaViewModel()
        val hasil = vm.arusBerita.take(1).toList()

        assertTrue(hasil.isNotEmpty(), "Data berita harusnya ada")
        assertEquals("Kotlin Multiplatform Rilis", hasil[0].judul)
    }

    @Test
    fun testCounter() = runTest {
        val vm = BeritaViewModel()

        assertEquals(0, vm.jumlahBaca.value)

        vm.bacaDetail(Berita("Tes", "Tes", "Tes"))

        assertEquals(1, vm.jumlahBaca.value)
    }
}