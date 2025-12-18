package com.zeyneparslan.hw2

import android.app.Dialog
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.room.Room
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.zeyneparslan.hw2.adapter.CustomRecyclerViewAdapter
import com.zeyneparslan.hw2.databinding.ActivityMainBinding
import com.zeyneparslan.hw2.db.Recipe
import com.zeyneparslan.hw2.db.RecipeDAO
import com.zeyneparslan.hw2.db.RecipeDatabase
import com.zeyneparslan.hw2.db.RecipeViewModel



class MainActivity : AppCompatActivity(), CustomRecyclerViewAdapter.RecyclerAdapterInterface {

    private lateinit var binding: ActivityMainBinding
    lateinit var adapter: CustomRecyclerViewAdapter
    private lateinit var db: RecipeDatabase
    private lateinit var dao: RecipeDAO
    private lateinit var recipeViewModel: RecipeViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val dbInstance = RecipeDatabase.getDatabase(this)
        val dbdao = dbInstance.getDao()

        this.db = dbInstance
        this.dao = dbdao

        adapter = CustomRecyclerViewAdapter(this)
        binding.recylerMed.layoutManager = LinearLayoutManager(this)
        binding.recylerMed.adapter = adapter

        recipeViewModel = ViewModelProvider(this)[RecipeViewModel::class.java]

        val createActivityIntentLauncher = registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result: ActivityResult ->
            if (result.resultCode == RESULT_OK) {
                val res = result.data
                val recipe = res?.getParcelableExtra<Recipe>("recipe")!!
                if (recipe.id == 0) {
                    recipeViewModel.addRecipe(recipe)
                } else {
                    recipeViewModel.updateRecipe(recipe) { }
                }
                updateData()
            }
        }

        binding.buttonAdd.setOnClickListener {
            val intent = Intent(this@MainActivity, SecondActivity::class.java)
            createActivityIntentLauncher.launch(intent)
        }

        recipeViewModel.readAllData.observe(this, Observer { recipes ->
            if (recipes.isEmpty()) {
                recipeViewModel.addRecipes(Recipe.prepareData())
            } else {
                adapter.setData(recipes)
            }
        })

    }

    private fun displayToast(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }

    override fun displayItem(recipe: Recipe) {
        val dialog = Dialog(this)
        dialog.setContentView(R.layout.dialog_details)

        val tvName = dialog.findViewById<TextView>(R.id.tvGtItemRecipeName)
        val tvDesc = dialog.findViewById<TextView>(R.id.tvGtItemRecipeDesc)
        val tvTime = dialog.findViewById<TextView>(R.id.tvGtItemRecipeTime)
        val btnClose = dialog.findViewById<Button>(R.id.btnDetails)
        val btnDelete = dialog.findViewById<Button>(R.id.btnDelete)

        tvName.text = recipe.name
        tvDesc.text = recipe.description
        tvTime.text = "${recipe.time} min"

        btnClose.setOnClickListener {
            dialog.dismiss()
        }

        btnDelete.setOnClickListener {
            dialog.dismiss()
            showDeleteConfirmationDialog(recipe)
        }

        dialog.show()
    }

    private fun showDeleteConfirmationDialog(recipe: Recipe) {
        val confirmDialog = Dialog(this)
        confirmDialog.setContentView(R.layout.dialog_confirm)

        val tvMessage = confirmDialog.findViewById<TextView>(R.id.tvConfirmMessage)
        val btnCancel = confirmDialog.findViewById<Button>(R.id.btnDetails)
        val btnYes = confirmDialog.findViewById<Button>(R.id.btnYes)

        tvMessage.text = getString(R.string.confirm_delete)

        btnCancel.setOnClickListener {
            confirmDialog.dismiss()
        }

        btnYes.setOnClickListener {
            confirmDialog.dismiss()
            recipeViewModel.deleteRecipe(recipe) { }
            updateData()
            displayToast(getString(R.string.recipe_deleted))
        }

        confirmDialog.show()
    }

    override fun onFavoriteToggled(recipe: Recipe) {
        recipeViewModel.updateRecipe(recipe) { }
    }

    override fun updateData() {
        recipeViewModel.readAllData.observe(this, Observer { recipes ->
            adapter.setData(recipes)
        })
    }
}
