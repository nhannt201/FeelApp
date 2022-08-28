
	 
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

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;


import android.util.Log;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.ImageView;
import android.widget.Toast;

import com.daimajia.androidanimations.library.Techniques;
import com.daimajia.androidanimations.library.YoYo;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;


	public class result_activity extends Activity {

	private TextView lbbottom;
	private RelativeLayout bottomr;
	private ImageView imgemotion_ek1;
	private TextView lbemotion;
	private TextView lbresult;
	private RelativeLayout tichcucrs;
	private TextView lbtichcucrs;
	private RelativeLayout tieucucrs;
	private TextView lbtieucucrs;

	private RelativeLayout bottomRP;
	private TextView btnGood;
	private TextView btnBad;

	private float score;
	private String input_move;

	@Override
	public void onCreate(Bundle savedInstanceState) {

		super.onCreate(savedInstanceState);
		setContentView(R.layout.result);

		FirebaseAnalytics.getInstance(this);

		//Effect load
		YoYo.with(Techniques.Landing).duration(1000).repeat(0).playOn(findViewById(R.id.page_result_ek1));

		Bundle bundle = getIntent().getExtras();
		String json_result = bundle.getString("results");//"{\"label\":\"0\",\"score\":0.96}";
		input_move = bundle.getString("input_move");//"Dịch bệnh khiến kinh tế khó khăn";
		Log.i("InputTextSpeech", input_move);


		bottomRP = findViewById(R.id.bottomRP);
		btnGood = findViewById(R.id.lbGoodRP);
		btnGood.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View view) {
				sendReport(1);
			}
		});
		btnBad = findViewById(R.id.lbBadRP);
		btnBad.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View view) {
				sendReport(0);
			}
		});
		imgemotion_ek1 = findViewById(R.id.imgemotion_ek1);
		lbtieucucrs = findViewById(R.id.lbtieucucrs);
		tieucucrs = findViewById(R.id.tieucucrs);
		tichcucrs= findViewById(R.id.tichcucrs);
		lbtichcucrs = findViewById(R.id.lbtichcucrs);
		bottomr = findViewById(R.id.suggestion);
		bottomr.setVisibility(View.INVISIBLE);
		lbbottom = (TextView) findViewById(R.id.lbbottom);
		lbbottom.setVisibility(View.INVISIBLE);
		lbbottom.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View view) {
				//Gửi data và nhận két quả
				new JsonTasks(result_activity.this, input_move,1);
			}
		});
		imgemotion_ek1 = (ImageView) findViewById(R.id.imgemotion_ek1);
		lbemotion = (TextView) findViewById(R.id.lbemotion);
		lbresult = (TextView) findViewById(R.id.lbresult);

		try {
			JSONObject obj = new JSONObject(json_result);
			String label = obj.getString("label");
			score = Float.parseFloat(obj.getString("score"))*100;
			int showscore = Math.round(score);
			if (label.equals("0")) {
				label = "Tiêu cực";
				lbbottom.setVisibility(View.VISIBLE);
				bottomr.setVisibility(View.VISIBLE);
				tieucucrs.setVisibility(View.VISIBLE);
				if (score >= 75) {
					lbemotion.setText(getString(R.string.lbN1));
					lbtieucucrs.setText(getString(R.string.lbTieuCc));
					imgemotion_ek1.setImageResource(R.drawable.rbuon);
				} else {
					lbemotion.setText(getString(R.string.lbN2));
					lbtieucucrs.setText(getString(R.string.lbTieuCc2));
					imgemotion_ek1.setImageResource(R.drawable.buon);
				}
			} else {
				label = "Tích cực";
				tichcucrs.setVisibility(View.VISIBLE);
				if (score >= 90) {
					lbemotion.setText(getString(R.string.lbP1));
					lbtichcucrs.setText(getString(R.string.lbTichCc));
					imgemotion_ek1.setImageResource(R.drawable.rvui);

				} else if (score > 70) {
					lbemotion.setText(getString(R.string.lbP2));
					lbtichcucrs.setText(getString(R.string.lbTichCc2));
					imgemotion_ek1.setImageResource(R.drawable.vui);

				} else {
					lbemotion.setText(getString(R.string.lbNP));
					lbtichcucrs.setText(getString(R.string.lbNormal));
					imgemotion_ek1.setImageResource(R.drawable.bthuong);

				}

			}
			lbresult.setText(label + " - " + Integer.toString(showscore) + "%" );

		} catch (JSONException e) {
			e.printStackTrace();
		}


	}

	public  void sendReport(int num) {
		Toast.makeText(this, getString(R.string.lbThankRP),
				Toast.LENGTH_SHORT).show();
		@SuppressLint("SimpleDateFormat") DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm:ss");
		String currentTime = df.format(Calendar.getInstance().getTime());		// Write a message to the database
		FirebaseDatabase database = FirebaseDatabase.getInstance();
		switch (num) {
			case 0:
				DatabaseReference myRef = database.getReference("nham_lan").push();
				myRef.child("time").setValue(currentTime);
				myRef.child("data").setValue(input_move);
				break;
			case 1:
				DatabaseReference myRef2 = database.getReference("chinh_xac").push();
				myRef2.child("time").setValue(currentTime);
				myRef2.child("data").setValue(input_move);
				break;
		}


		bottomRP.setVisibility(View.INVISIBLE);
	}

		@Override
		public void onBackPressed() {
			Intent intent = new Intent(result_activity.this, home_activity.class);
			startActivity(intent);
		}

}


	