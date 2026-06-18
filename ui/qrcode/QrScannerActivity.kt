package com.example.ucrtb.ui.qrcode
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.journeyapps.barcodescanner.ScanOptions
class QrScannerActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        scanQRCode()
    }
    private fun scanQRCode() {
        val options = ScanOptions().apply {
            setDesiredBarcodeFormats(ScanOptions.QR_CODE)
            setPrompt("Наведите камеру на QR-код")
            setCameraId(0)
            setBeepEnabled(true)
            setBarcodeImageEnabled(true)
            setOrientationLocked(false)
        }
        barcodeLauncher.launch(options)
    }
    private val barcodeLauncher = registerForActivityResult(
        com.journeyapps.barcodescanner.ScanContract()
    ) { result ->
        if (result.contents != null) {
            val resultIntent = Intent().apply {
                putExtra("QR_RESULT", result.contents)
            }
            setResult(RESULT_OK, resultIntent)
            Toast.makeText(this, "QR: ${result.contents}", Toast.LENGTH_LONG).show()
        } else {
            // Отмена
            setResult(RESULT_CANCELED)
            Toast.makeText(this, "Отменено", Toast.LENGTH_SHORT).show()
        }
        finish()
    }
}