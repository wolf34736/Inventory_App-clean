package com.example.myapplication;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;

import androidx.appcompat.app.AppCompatActivity;

import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.VolleyLog;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.UnsupportedEncodingException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

public class MainActivity extends AppCompatActivity implements AdapterView.OnItemClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //order Spinner             *********************************************************************
        Spinner orderSpin = findViewById(R.id.order);
        String[] orderString = {"Market", "Wix", "Etsy", "Inventory", "email/text", "Social Media", "Other"};
        ArrayAdapter<String> orderAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, orderString);
        orderAdapter.setDropDownViewResource((android.R.layout.simple_spinner_dropdown_item));
        orderSpin.setAdapter(orderAdapter);
        orderSpin.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selected = parent.getItemAtPosition(position).toString();
                //Toast.makeText(MainActivity.this, "Selected: " + selected, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }

        });

        //product spinner             *********************************************************************
        Spinner productSpin = findViewById(R.id.product);
        String[] productString = {"Hooded Towel", "Shirt", "Apron",  "Glass", "Hoodie Zip", "Hoodie Pullover", "Polo", "Blanket", "Kid's Apron", "With Monogram", "Dry Fit Tee", "Malee Collection", "Other"};
        ArrayAdapter<String> productAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, productString);
        productSpin.setAdapter(productAdapter);
        productSpin.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selected = parent.getItemAtPosition(position).toString();
                //Toast.makeText(MainActivity.this,"Selected: " + selected, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        //type spinner             *********************************************************************
        Spinner typeSpin = findViewById(R.id.type);
        String[] typeString = {"Standard", "Upgrade Texture", "Upgrade Regular"};
        ArrayAdapter<String> typeAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, typeString);
        typeSpin.setAdapter(typeAdapter);
        typeSpin.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selected = parent.getItemAtPosition(position).toString();
                //Toast.makeText(MainActivity.this,"Selected: " + selected, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        //spinner size
        Spinner sizeSpin = findViewById(R.id.size);
        String[] sizeString = {"One Size", "XS", "S", "M", "L", "XL", "XXL", "3XL", "4XL"};
        ArrayAdapter<String> sizeAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, sizeString);
        sizeSpin.setAdapter(sizeAdapter);
        sizeSpin.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selected = parent.getItemAtPosition(position).toString();
                //Toast.makeText(MainActivity.this,"Selected: " + selected, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        //spinner fit
        Spinner fitSpin = findViewById(R.id.fit);
        String[] fitString = {"Unisex/Men's", "Ladies"};
        ArrayAdapter<String> fitAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, fitString);
        fitSpin.setAdapter(fitAdapter);
        fitSpin.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selected = parent.getItemAtPosition(position).toString();
                //Toast.makeText(MainActivity.this,"Selected: " + selected, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        //spinner payment
        Spinner paymentSpin = findViewById(R.id.payment);
        String[] paymentString = {"Cash", "Credit", "Check", "Venmo", "Paypal", "Cash App", "Other"};
        ArrayAdapter<String> paymentAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, paymentString);
        paymentSpin.setAdapter(paymentAdapter);
        paymentSpin.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selected = parent.getItemAtPosition(position).toString();
                //Toast.makeText(MainActivity.this,"Selected: " + selected, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });


    }


    public void send(View v) throws JSONException {
        Log.d("button", "send: button pressed");


        //getting answers from user
        String[] answers = new String[11];
        answers[0] = ((Spinner) findViewById(R.id.order)).getSelectedItem().toString();
        answers[1] = ((EditText) findViewById(R.id.price)).getText().toString();
        answers[2] = ((Spinner) findViewById(R.id.product)).getSelectedItem().toString();
        answers[3] = ((EditText) findViewById(R.id.design)).getText().toString();
        answers[4] = ((Spinner) findViewById(R.id.type)).getSelectedItem().toString();
        answers[5] = ((Spinner) findViewById(R.id.size)).getSelectedItem().toString();
        answers[6] = ((EditText) findViewById(R.id.productColor)).getText().toString();
        answers[7] = ((Spinner) findViewById(R.id.fit)).getSelectedItem().toString();
        answers[8] = ((EditText) findViewById(R.id.character)).getText().toString();
        answers[9] = ((Spinner) findViewById(R.id.payment)).getSelectedItem().toString();
        answers[10] = ((EditText) findViewById(R.id.notes)).getText().toString();


        int quantity = 1;
        String numbers = "1234567890";
        String quantityString = ((EditText) findViewById(R.id.quantity)).getText().toString();
        if(quantityString.length() < 1){//check if nothing was written
            quantityString = "1";
        }
        else {
            for (char c : quantityString.toCharArray()) {//check if quantityString only contains numbers
                if (!numbers.contains(c + "")) {
                    quantityString = "1";
                    Toast.makeText(MainActivity.this, "You enter quantity with something other than numbers.", Toast.LENGTH_SHORT).show();
                    break;
                }
            }
        }
        quantity = Integer.parseInt(quantityString);
        if(quantity < 1){
            quantity = 1;
        }
        Toast.makeText(MainActivity.this,"Adding " + quantity + " rows to the google sheet", Toast.LENGTH_SHORT).show();
        for(int i = 0; i < quantity; i++){
            appendRow(answers);
        }


    }
    //append to sheet
    private void appendRow(String[] row) throws JSONException {
        Log.d("appendRow", "appendRow called");
        //day and time
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm:ss"));
        String date = timestamp.substring(0,timestamp.indexOf(' '));
        StringRequest stringRequest = new StringRequest(
                Request.Method.POST,
                "https://script.google.com/",/*remove the actual link*/
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        // Data added successfully — show a Toast or update UI
                        startActivity(new Intent(getApplicationContext(), MainActivity.class));
                        Toast.makeText(MainActivity.this,"Sending to Sheet", Toast.LENGTH_SHORT).show();
                        Log.d("onResponse", "yes " + response);
                        String cols = "";
                        for(String rows: row){
                            cols += rows +"";
                        }
                        Log.d("Row",cols);
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // Show error message
                        Toast.makeText(MainActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_LONG).show();
                        Log.d("onResponse", "error");
                    }
                }
        )        {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("timestamp", timestamp); // Set dynamically if needed
                params.put("date", date);
                params.put("order", row[0]);
                params.put("price", row[1]);
                params.put("product", row[2]);
                params.put("design", row[3]);
                params.put("type", row[4]);
                params.put("size", row[5]);
                params.put("productColor", row[6]);
                params.put("fit", row[7]);
                params.put("character", row[8]);
                params.put("payment", row[9]);
                params.put("notes", row[10]);
                return params;
                //sheet.appendRow([timestamp,date,order,price,product,design,type,size,productColor,fit,payment,notes,design,character]);
            }
        };
        Log.d("StringRequest", "SR " + stringRequest.toString());
        //Log.d("StringRequest getBodyContentType", stringRequest.+"");
        RequestQueue queue = Volley.newRequestQueue(this);

        queue.add(stringRequest);
    }

    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

    }
}
