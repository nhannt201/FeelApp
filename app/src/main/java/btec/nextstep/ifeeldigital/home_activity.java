
	 
	/*
	 *	This content is generated from the API File Info.
	 *	(Alt+Shift+Ctrl+I).
	 *
	 *	@desc 		
	 *	@file 		ui_ux_ifeel_digital
	 *	@date 		1632196942275
	 *	@title 		iFeel Digital
	 *	@author 	
	 *	@keywords 	
	 *	@generator 	Export Kit v1.3.figma
	 *
	 */
	

package btec.nextstep.ifeeldigital;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.os.Bundle;


import android.speech.RecognitionListener;
import android.speech.RecognizerIntent;
import android.speech.SpeechRecognizer;
import android.util.Log;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.ImageView;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.daimajia.androidanimations.library.Techniques;
import com.daimajia.androidanimations.library.YoYo;
import com.google.firebase.analytics.FirebaseAnalytics;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

	public class home_activity extends Activity implements
			RecognitionListener {
		private static final int REQUEST_RECORD_PERMISSION = 100;
		private String returnedText;
		private ProgressBar progressBar;
		private SpeechRecognizer speech = null;
		private Intent recognizerIntent;
		private String LOG_TAG = "HomeActivity_VoiceRecord";

		private ToggleButton btnspeak;
		private TextView lbabout;
		private  View btnabout;
	@Override
	public void onCreate(Bundle savedInstanceState) {

		super.onCreate(savedInstanceState);
		setContentView(R.layout.home);

		FirebaseAnalytics.getInstance(this);
		btnabout = findViewById(R.id.btnabout);
		lbabout = (TextView) findViewById(R.id.lbabout);
		lbabout.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View view) {
				Intent intent = new Intent(home_activity.this, aboutus_activity.class);
				startActivity(intent);
			}
		});

		speech = SpeechRecognizer.createSpeechRecognizer(this);
		Log.i(LOG_TAG, "isRecognitionAvailable: " + SpeechRecognizer.isRecognitionAvailable(this));
		speech.setRecognitionListener(this);
		recognizerIntent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
		recognizerIntent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "vi-VN");
		recognizerIntent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE,
				"vi-VN");
		recognizerIntent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL,
				RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
		recognizerIntent.putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1); //so ket qua tra ve, mac 3 nhung chi de 1

		//YoYo.with(Techniques.FadeIn).duration(500).repeat(1).playOn(findViewById(R.id.grpabout));
		//YoYo.with(Techniques.FadeIn).duration(500).repeat(1).playOn(findViewById(R.id.grpspeak));

		progressBar = findViewById(R.id.progressBar1);
		btnspeak = findViewById(R.id.btnspeak);
		btnspeak.setText(getString(R.string.lbspeak_string));
		btnspeak.setTextOn(getString(R.string.lblisten));
		btnspeak.setTextOff(getString(R.string.lbspeak_string));
		btnspeak.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {

			@Override
			public void onCheckedChanged(CompoundButton buttonView,
										 boolean isChecked) {
				if (isChecked) {
					progressBar.setVisibility(View.VISIBLE);
					progressBar.setIndeterminate(true);
					lbabout.setVisibility(View.INVISIBLE);
					btnabout.setVisibility(View.INVISIBLE);

					if(ContextCompat.checkSelfPermission(home_activity.this, Manifest.permission.RECORD_AUDIO)
							+ ContextCompat.checkSelfPermission(
							home_activity.this,Manifest.permission.INTERNET)
							== PackageManager.PERMISSION_GRANTED) {
						speech.startListening(recognizerIntent);

					} else { //yeu cau quyen
						ActivityCompat.requestPermissions
								(home_activity.this,
										new String[]{Manifest.permission.RECORD_AUDIO},
										REQUEST_RECORD_PERMISSION);
					}

				} else {
					progressBar.setIndeterminate(false);
					progressBar.setVisibility(View.INVISIBLE);
					lbabout.setVisibility(View.VISIBLE);
					btnabout.setVisibility(View.VISIBLE);
					speech.stopListening();
				}
			}
		});

	}

		@Override
		public void onBackPressed() {
			finishAffinity();
			finish();
		}
		/**@Override
		protected void onDestroy() {
			progressBar.setIndeterminate(false);
			progressBar.setVisibility(View.INVISIBLE);
			lbabout.setVisibility(View.VISIBLE);
			btnabout.setVisibility(View.VISIBLE);
			speech.stopListening();
			super.onDestroy();
		}**/



		@Override
		public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
			super.onRequestPermissionsResult(requestCode, permissions, grantResults);
			switch (requestCode) {
				case REQUEST_RECORD_PERMISSION:
					if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
						speech.startListening(recognizerIntent);
					} else {
						Toast.makeText(home_activity.this, "Permission Denied!", Toast
								.LENGTH_SHORT).show();
					}
			}
		}

		@Override
		public void onResume() {
			super.onResume();
		}

		@Override
		protected void onPause() {
			super.onPause();

		}

		@Override
		protected void onStop() {
			super.onStop();
			if (speech != null) {
				speech.destroy();
				Log.i(LOG_TAG, "destroy");
			}
		}


		@Override
		public void onBeginningOfSpeech() {
			Log.i(LOG_TAG, "onBeginningOfSpeech");
			progressBar.setIndeterminate(false);
			progressBar.setMax(10);
		}

		@Override
		public void onBufferReceived(byte[] buffer) {
			Log.i(LOG_TAG, "onBufferReceived: " + buffer);
		}

		@Override
		public void onEndOfSpeech() {
			Log.i(LOG_TAG, "onEndOfSpeech");
			progressBar.setIndeterminate(true);
			btnspeak.setChecked(false);
		}

		@Override
		public void onError(int errorCode) {
			String errorMessage = getErrorText(errorCode);
			Log.d(LOG_TAG, "FAILED " + errorMessage);
			returnedText = (errorMessage);
			btnspeak.setChecked(false);
		}

		@Override
		public void onEvent(int arg0, Bundle arg1) {
			Log.i(LOG_TAG, "onEvent");
		}

		@Override
		public void onPartialResults(Bundle arg0) {
			Log.i(LOG_TAG, "onPartialResults");
		}

		@Override
		public void onReadyForSpeech(Bundle arg0) {
			Log.i(LOG_TAG, "onReadyForSpeech");
		}

		@Override
		public void onResults(Bundle results) {
			Log.i(LOG_TAG, "onResults");
			ArrayList<String> matches = results
					.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION);
			String text = "";
			for (String result : matches)
				text += result;// + "\n";

			returnedText = (text);
			//Gửi data và nhận két quả
			new JsonTasks( this, returnedText,0);
		}

		@Override
		public void onRmsChanged(float rmsdB) {
			Log.i(LOG_TAG, "onRmsChanged: " + rmsdB);
			progressBar.setProgress((int) rmsdB);
		}

		public static String getErrorText(int errorCode) {
			String message;
			switch (errorCode) {
				case SpeechRecognizer.ERROR_AUDIO:
					message = "Audio recording error";
					break;
				case SpeechRecognizer.ERROR_CLIENT:
					message = "Client side error";
					break;
				case SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS:
					message = "Insufficient permissions";
					break;
				case SpeechRecognizer.ERROR_NETWORK:
					message = "Network error";
					break;
				case SpeechRecognizer.ERROR_NETWORK_TIMEOUT:
					message = "Network timeout";
					break;
				case SpeechRecognizer.ERROR_NO_MATCH:
					message = "No match";
					break;
				case SpeechRecognizer.ERROR_RECOGNIZER_BUSY:
					message = "RecognitionService busy";
					break;
				case SpeechRecognizer.ERROR_SERVER:
					message = "error from server";
					break;
				case SpeechRecognizer.ERROR_SPEECH_TIMEOUT:
					message = "No speech input";
					break;
				default:
					message = "Didn't understand, please try again.";
					break;
			}
			return message;
		}


}
	
	