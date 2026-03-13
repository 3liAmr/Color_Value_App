    package com.example.color_value_app

    import android.graphics.Color
    import android.os.Bundle
    import android.view.*
    import android.widget.TextView
    import androidx.appcompat.widget.Toolbar
    import androidx.fragment.app.Fragment
    import androidx.lifecycle.lifecycleScope
    import androidx.navigation.fragment.findNavController
    import kotlinx.coroutines.Dispatchers
    import kotlinx.coroutines.launch

    class DetailsFragment : Fragment() {

        override fun onCreateView(
            inflater: LayoutInflater,
            container: ViewGroup?,
            savedInstanceState: Bundle?
        ): View {



            val view = inflater.inflate(R.layout.fragment_detail, container, false)

            val hex = arguments?.getString("hex") ?: "#FFFFFF"

            val id = arguments?.getInt("id")?: 0

            val name  = arguments?.getString("name") ?: ""

            val db = ColorDatabase.getDatabase(requireContext())

            val toolbar = view.findViewById<Toolbar>(R.id.toolbar)



            toolbar.setNavigationIcon(
                androidx.appcompat.R.drawable.abc_ic_ab_back_material
            )
            toolbar.setNavigationOnClickListener {

                findNavController().popBackStack()

            }


            toolbar.inflateMenu(R.menu.delete_btn)
            toolbar.setOnMenuItemClickListener {

                if (it.itemId == R.id.action_delete) {

                    lifecycleScope.launch {
                        launch(Dispatchers.IO){
                            val color = color(id,hex,name)

                            db.colorDao().delete(color)
                        }.join()



                        findNavController().navigateUp()

                    }



                    true
                } else {
                    false
                }
            }




            val colorView = view.findViewById<View>(R.id.colorPreview)
            val hexText = view.findViewById<TextView>(R.id.hexText)

            colorView.setBackgroundColor(Color.parseColor(hex))
            hexText.text = hex

            return view
        }
    }