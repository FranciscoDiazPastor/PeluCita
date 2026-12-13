package com.example.pelucita.recycler
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.pelucita.R
import com.example.pelucita.databinding.LayoutItemBinding

class ServicioAdapter(
    private val onFavoriteClick: (Servicio) -> Unit
) : ListAdapter<Servicio, ServicioAdapter.ServicioViewHolder>(DIFF) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ServicioViewHolder {
        val binding = LayoutItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ServicioViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ServicioViewHolder, position: Int) {
        holder.bind(getItem(position), onFavoriteClick)
    }

    class ServicioViewHolder(private val binding: LayoutItemBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(servicio: Servicio, onFavoriteClick: (Servicio) -> Unit) {
            val context = binding.root.context
            binding.tvNombre.text = servicio.nombre
            binding.tvDescripcion.text = servicio.descripcion
            binding.tvPrecio.text = context.getString(R.string.price_format, servicio.precio)
            binding.tvDuracion.text = context.getString(R.string.duration_format, servicio.duracionMin)
            binding.btnFavorite.setImageResource(
                if (servicio.isFavorite) R.drawable.ic_favorite else R.drawable.ic_favorite_border
            )

            binding.btnFavorite.setOnClickListener { onFavoriteClick(servicio) }
        }
    }
    companion object {
        val DIFF = object : DiffUtil.ItemCallback<Servicio>() {
            override fun areItemsTheSame(old: Servicio, new: Servicio) = old.id == new.id
            override fun areContentsTheSame(old: Servicio, new: Servicio) = old == new
        }
    }
}
