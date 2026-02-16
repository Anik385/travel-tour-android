package com.example.traveltourapplication.activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.pdf.PdfDocument;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import com.example.traveltourapplication.R;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class VoucherActivity extends AppCompatActivity {

    private TextView voucherReferenceTextView, tourTitleTextView, travelDateTextView,
            passengersTextView, totalAmountTextView, passengerNameTextView;
    private Button downloadPdfButton, shareVoucherButton;

    private String bookingReference;
    private String tourTitle;
    private String travelDate;
    private int passengers;
    private double totalAmount;
    private String passengerName;
    private File voucherFile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_voucher);

        // Get data from intent
        getIntentData();

        // Initialize views
        voucherReferenceTextView = findViewById(R.id.voucher_reference_text_view);
        tourTitleTextView = findViewById(R.id.tour_title_text_view);
        travelDateTextView = findViewById(R.id.travel_date_text_view);
        passengersTextView = findViewById(R.id.passengers_text_view);
        totalAmountTextView = findViewById(R.id.total_amount_text_view);
        passengerNameTextView = findViewById(R.id.passenger_name_text_view);
        downloadPdfButton = findViewById(R.id.download_pdf_button);
        shareVoucherButton = findViewById(R.id.share_voucher_button);

        // Set data to views
        voucherReferenceTextView.setText("Voucher #: " + bookingReference);
        tourTitleTextView.setText(tourTitle);
        travelDateTextView.setText("Date: " + travelDate);
        passengersTextView.setText("Passengers: " + passengers);
        totalAmountTextView.setText("Amount Paid: $" + totalAmount);
        passengerNameTextView.setText("Passenger: " + passengerName);

        // Setup buttons
        downloadPdfButton.setOnClickListener(v -> {
            generateAndSavePDF();
        });

        shareVoucherButton.setOnClickListener(v -> {
            shareVoucher();
        });

        // Setup back button
        findViewById(R.id.back_button).setOnClickListener(v -> onBackPressed());
    }

    private void getIntentData() {
        Intent intent = getIntent();
        bookingReference = intent.getStringExtra("BOOKING_REFERENCE");
        tourTitle = intent.getStringExtra("TOUR_TITLE");
        travelDate = intent.getStringExtra("TRAVEL_DATE");
        passengers = intent.getIntExtra("PASSENGERS", 1);
        totalAmount = intent.getDoubleExtra("TOTAL_AMOUNT", 0.0);
        passengerName = intent.getStringExtra("PASSENGER_NAME");
    }

    private void generateAndSavePDF() {
        try {
            // Create PDF document
            PdfDocument document = new PdfDocument();

            // Create page info (A4 size: 595 x 842 points)
            PdfDocument.PageInfo pageInfo = new PdfDocument.PageInfo.Builder(595, 842, 1).create();
            PdfDocument.Page page = document.startPage(pageInfo);
            android.graphics.Canvas canvas = page.getCanvas();
            Paint paint = new Paint();

            // Set background color
            canvas.drawColor(Color.WHITE);

            // Set text properties
            paint.setColor(Color.BLACK);
            paint.setTextSize(12);

            // Draw voucher content
            float x = 50, y = 50;

            // Title
            paint.setTextSize(20);
            paint.setFakeBoldText(true);
            canvas.drawText("TRAVELTOUR VOUCHER", x, y, paint);

            // Voucher details
            paint.setTextSize(12);
            paint.setFakeBoldText(false);
            y += 30;
            canvas.drawText("Voucher #: " + bookingReference, x, y, paint);
            y += 20;
            String currentDate = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
            canvas.drawText("Issued Date: " + currentDate, x, y, paint);
            y += 30;

            // Tour Details
            paint.setFakeBoldText(true);
            canvas.drawText("TOUR DETAILS", x, y, paint);
            paint.setFakeBoldText(false);
            y += 20;
            canvas.drawText("Tour: " + tourTitle, x, y, paint);
            y += 20;
            canvas.drawText("Travel Date: " + travelDate, x, y, paint);
            y += 20;
            canvas.drawText("Passengers: " + passengers, x, y, paint);
            y += 20;
            canvas.drawText("Passenger: " + passengerName, x, y, paint);
            y += 30;

            // Payment Details
            paint.setFakeBoldText(true);
            canvas.drawText("PAYMENT DETAILS", x, y, paint);
            paint.setFakeBoldText(false);
            y += 20;
            canvas.drawText("Total Amount: $" + totalAmount, x, y, paint);
            y += 20;
            canvas.drawText("Status: CONFIRMED", x, y, paint);
            y += 30;

            // Company Info
            paint.setFakeBoldText(true);
            canvas.drawText("TRAVELTOUR COMPANY", x, y, paint);
            paint.setFakeBoldText(false);
            y += 20;
            canvas.drawText("Email: support@traveltour.com", x, y, paint);
            y += 15;
            canvas.drawText("Phone: +1 234 567 8900", x, y, paint);
            y += 15;
            canvas.drawText("Website: www.traveltour.com", x, y, paint);
            y += 30;

            // Terms & Conditions
            paint.setFakeBoldText(true);
            canvas.drawText("TERMS & CONDITIONS", x, y, paint);
            paint.setFakeBoldText(false);
            y += 20;
            canvas.drawText("1. Present this voucher at check-in", x, y, paint);
            y += 15;
            canvas.drawText("2. Valid only for the specified date", x, y, paint);
            y += 15;
            canvas.drawText("3. Non-transferable and non-refundable", x, y, paint);
            y += 15;
            canvas.drawText("4. ID proof required for verification", x, y, paint);

            document.finishPage(page);

            // Save PDF to external storage
            File downloadsDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
            String fileName = "TravelVoucher_" + bookingReference + ".pdf";
            voucherFile = new File(downloadsDir, fileName);

            try {
                FileOutputStream fos = new FileOutputStream(voucherFile);
                document.writeTo(fos);
                document.close();
                fos.close();

                runOnUiThread(() -> {
                    Toast.makeText(VoucherActivity.this,
                            "Voucher saved to Downloads folder", Toast.LENGTH_LONG).show();

                    // Open the PDF file
                    openPdfFile();
                });

            } catch (IOException e) {
                e.printStackTrace();
                runOnUiThread(() -> {
                    Toast.makeText(VoucherActivity.this,
                            "Failed to save PDF: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
            runOnUiThread(() -> {
                Toast.makeText(VoucherActivity.this,
                        "Error generating PDF: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            });
        }
    }

    private void openPdfFile() {
        try {
            // Get URI using FileProvider
            Uri pdfUri = FileProvider.getUriForFile(
                    this,
                    getPackageName() + ".provider",
                    voucherFile
            );

            // Create intent to view PDF
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setDataAndType(pdfUri, "application/pdf");
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

            // Check if there's an app to handle PDFs
            if (intent.resolveActivity(getPackageManager()) != null) {
                startActivity(intent);
            } else {
                Toast.makeText(this, "No PDF viewer app found", Toast.LENGTH_SHORT).show();
            }

        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Cannot open PDF file", Toast.LENGTH_SHORT).show();
        }
    }

    private void shareVoucher() {
        if (voucherFile == null || !voucherFile.exists()) {
            Toast.makeText(this, "Please generate voucher first", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            // Get URI using FileProvider
            Uri pdfUri = FileProvider.getUriForFile(
                    this,
                    getPackageName() + ".provider",
                    voucherFile
            );

            // Create share intent
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("application/pdf");
            shareIntent.putExtra(Intent.EXTRA_STREAM, pdfUri);
            shareIntent.putExtra(Intent.EXTRA_SUBJECT, "TravelTour Booking Voucher: " + bookingReference);
            shareIntent.putExtra(Intent.EXTRA_TEXT,
                    "TravelTour Booking Voucher\n" +
                            "Booking Reference: " + bookingReference + "\n" +
                            "Tour: " + tourTitle + "\n" +
                            "Travel Date: " + travelDate + "\n" +
                            "Passengers: " + passengers + "\n" +
                            "Total Amount: $" + totalAmount);

            shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

            // Start share activity
            startActivity(Intent.createChooser(shareIntent, "Share Voucher via"));

        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Cannot share voucher: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    // Helper method to check if external storage is available
    private boolean isExternalStorageWritable() {
        String state = Environment.getExternalStorageState();
        return Environment.MEDIA_MOUNTED.equals(state);
    }
}