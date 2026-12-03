package org.baltimorecityschool.filestoragemj;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        try {
            createFile();
            readFile();
        } catch (IOException e) {
            Log.d("EEEEEEEEE", "IOExpection caught: " + e.toString());
        }
    }

    protected void createFile() throws IOException {
        // create an empty file in the phone file storage system
        //name myFile.txt
        FileOutputStream f0ut = openFileOutput("myFile.txt", Context.MODE_PRIVATE);

        //create a sting that will later become the contents of our file
        String contents0fFile = "This is a test of file.";

        // get the bytes of that string and tell out f-o-s to write into the file
        f0ut.write(contents0fFile.getBytes());

        // end your connection to the file
        f0ut.close();
    }

    protected void readFile () throws IOException {

        // open the file for input

        FileInputStream fIn = openFileInput("myFile.txt");

        // create empty string to read in and store the contents of that file

        String fileBody = "";

        // loop to read each byte of the file, convert to a char, and add to string

        int ch;
        while ( (ch = fIn.read()) != -1 ){
            fileBody += Character.toString((char) ch);
        }

        Log.d("AAAAAAAAAAAA", "Your file contents were:");
        Log.d("AAAAAAAAAAAA", fileBody);

        // ALWAYS close your connection
        fIn.close();
    }

}