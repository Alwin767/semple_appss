import android.app.AlertDialog
import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.alwin.R

class CustomerActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_customer) // ganti dengan layout XML kamu

        val btnDelete = findViewById<ImageView>(R.id.btnDelete)

        btnDelete.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Hapus Customer")
                .setMessage("Apakah Anda yakin ingin menghapus customer ini?")
                .setPositiveButton("Ya") { dialog, which ->
                    Toast.makeText(this, "Customer dihapus", Toast.LENGTH_SHORT).show()
                    // Tambahkan aksi hapus data di sini
                }
                .setNegativeButton("Batal", null)
                .show()
        }
    }
}
