package com.example.pelucita.viewmodels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pelucita.recycler.Servicio
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

class ListViewModel : ViewModel() {
    private val _servicios = MutableStateFlow(initialServicios())
    private val _query = MutableStateFlow("")
    private val _ascending = MutableStateFlow(true)

    val items: StateFlow<List<Servicio>> =
        combine(_servicios, _query, _ascending) { lista, query, asc ->
            val filtrados = lista.filter {
                it.nombre.contains(query.trim(), ignoreCase = true)
            }
            if (asc) filtrados.sortedBy { it.nombre }
            else filtrados.sortedByDescending { it.nombre }
        }.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    fun setQuery(texto: String) {
        _query.value = texto
    }

    fun toggleSort() {
        _ascending.update { !it }
    }

    fun toggleFavorite(id: Int) {
        _servicios.update { lista ->
            lista.map { if (it.id == id) it.copy(isFavorite = !it.isFavorite) else it }
        }
    }
    private fun initialServicios() = listOf(
        Servicio(1, "Corte de pelo", "Corte a tijera o maquinilla, adaptado a tu estilo.", 15, 30),
        Servicio(2, "Corte y barba", "Corte completo y arreglo de barba con toalla caliente.", 22, 45, true),
        Servicio(3, "Tinte completo", "Color de raíz a puntas con productos sin amoniaco.", 45, 90),
        Servicio(4, "Mechas", "Mechas o balayage para dar luz a tu melena.", 60, 120, true),
        Servicio(5, "Peinado para eventos", "Recogidos y peinados para bodas y celebraciones.", 25, 40),
        Servicio(6, "Tratamiento hidratante", "Mascarilla nutritiva para cabello seco o dañado.", 18, 30),
        Servicio(7, "Manicura", "Limado, cutículas y esmaltado.", 12, 30)
    )
}