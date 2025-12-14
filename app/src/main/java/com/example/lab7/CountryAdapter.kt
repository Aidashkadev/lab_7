package com.example.lab7

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.snackbar.Snackbar
import de.hdodenhof.circleimageview.CircleImageView


class CountryAdapter(
    private val countryName: List<String>,
    private val countryDetail: List<String>,
    private val countryCapital: List<String>,
    private val countryFlag: List<Int>,
    private val context: Context
) : RecyclerView.Adapter<CountryAdapter.CountryViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CountryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.card_design, parent, false)
        return CountryViewHolder(view)
    }

    override fun onBindViewHolder(holder: CountryViewHolder, position: Int) {

        holder.countryName.text = countryName[position]
        holder.countryDetail.text = countryDetail[position]
        holder.countryCapital.text = "Capital: ${countryCapital[position]}"
        holder.countryFlag.setImageResource(countryFlag[position])

        holder.cardView.setOnClickListener {

            when (position) {
                0, 1 -> {
                    Toast.makeText(
                        context,
                        countryName[position],
                        Toast.LENGTH_SHORT
                    ).show()
                }

                2, 3 -> {
                    Snackbar.make(
                        holder.cardView,
                        countryCapital[position],
                        Snackbar.LENGTH_SHORT
                    ).show()
                }

                else -> {
                    AlertDialog.Builder(context)
                        .setTitle(countryName[position])
                        .setMessage("Capital: ${countryCapital[position]}")
                        .setPositiveButton("OK", null)
                        .show()
                }
            }
        }
    }

    override fun getItemCount(): Int {
        return countryName.size
    }

    class CountryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val countryName: TextView =
            itemView.findViewById(R.id.countryName)

        val countryDetail: TextView =
            itemView.findViewById(R.id.countryDetail)

        val countryCapital: TextView =
            itemView.findViewById(R.id.countryCapital)

        val countryFlag: CircleImageView =
            itemView.findViewById(R.id.countryFlag)

        val cardView: CardView =
            itemView.findViewById(R.id.cardView)
    }
}

private fun CircleImageView.setImageResource(i: Int) {}

private fun CardView.setOnClickListener(function: () -> Unit) {}
