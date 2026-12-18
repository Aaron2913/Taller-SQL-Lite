package com.example.myapplication3

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

/**
 * Adaptador para RecyclerView que muestra el listado del historial de medidores.
 */
class MedidorAdapter(
    private var listaMedidores: List<Medidor>
) : RecyclerView.Adapter<MedidorAdapter.MedidorViewHolder>() {

    class MedidorViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvItemCodigo: TextView = itemView.findViewById(R.id.tvItemCodigo)
        val tvItemFecha: TextView = itemView.findViewById(R.id.tvItemFecha)
        val tvItemId: TextView = itemView.findViewById(R.id.tvItemId)
        val tvItemNumero: TextView = itemView.findViewById(R.id.tvItemNumero)
        val tvItemBarrio: TextView = itemView.findViewById(R.id.tvItemBarrio)
        val tvItemCoordenadas: TextView = itemView.findViewById(R.id.tvItemCoordenadas)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MedidorViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_medidor, parent, false)
        return MedidorViewHolder(view)
    }

    override fun onBindViewHolder(holder: MedidorViewHolder, position: Int) {
        val medidor = listaMedidores[position]

        holder.tvItemCodigo.text = "Código: ${medidor.codigoMedidor}"
        holder.tvItemFecha.text = medidor.fecha
        holder.tvItemId.text = "ID: #${medidor.id}"
        holder.tvItemNumero.text = "Número: ${medidor.numeroMedidor}"
        holder.tvItemBarrio.text = "Barrio: ${medidor.barrio}"
        holder.tvItemCoordenadas.text = "GPS: Lat ${medidor.latitud}, Lng ${medidor.longitud}"
    }

    override fun getItemCount(): Int = listaMedidores.size

    /**
     * Actualiza la lista expuesta en el RecyclerView y refresca la interfaz.
     */
    fun updateData(nuevaLista: List<Medidor>) {
        this.listaMedidores = nuevaLista
        notifyDataSetChanged()
    }
}