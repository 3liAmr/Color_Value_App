import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.color_value_app.R
import com.example.color_value_app.color
import androidx.core.graphics.toColorInt

class ColorAdapter(
    private val list: List<color>,
    private val onClick: (color) -> Unit
) : RecyclerView.Adapter<ColorAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {

        val colorView: View = view.findViewById(R.id.colorView)
        val hexText: TextView = view.findViewById(R.id.hexText)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.container, parent, false)

        return ViewHolder(view)
    }



    override fun getItemCount(): Int = list.size



    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val color = list[position]

        holder.hexText.text = color.hex

        holder.colorView.setBackgroundColor(
            color.hex.toColorInt()

        )

        holder.itemView.setOnClickListener {
            onClick(color)
        }
    }
}