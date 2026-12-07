package com.example.educafe.Adaptador

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.educafe.R

class GaleriaAdaptador(private var urls: List<String>) :
    RecyclerView.Adapter<GaleriaAdaptador.GaleriaViewHolder>() {

    class GaleriaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgGaleria: ImageView = itemView.findViewById(R.id.imgGaleria)
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GaleriaViewHolder {
        val vista = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_galeria, parent, false)
        return GaleriaViewHolder(vista)
    }


    override fun onBindViewHolder(holder: GaleriaViewHolder, position: Int) {
        Glide.with(holder.itemView.context)
            .load(urls[position])
            .placeholder(R.drawable.ic_productos)
            .error(R.drawable.ic_productos)
            .centerCrop()
            .into(holder.imgGaleria)
    }


    override fun getItemCount(): Int = urls.size

    fun actualizarLista(nuevas: List<String>) {
        urls = nuevas
        notifyDataSetChanged()
    }
}
