
	 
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
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import com.google.firebase.analytics.FirebaseAnalytics;

	public class aboutus_activity extends Activity {
	private TextView lbappname;
	@SuppressLint("SetTextI18n")
	@Override
	public void onCreate(Bundle savedInstanceState) {

		super.onCreate(savedInstanceState);
		setContentView(R.layout.aboutus);

		FirebaseAnalytics.getInstance(this);

		lbappname = findViewById(R.id.lbappname);

		String versionName = BuildConfig.VERSION_NAME;
		lbappname.setText(getString(R.string.lbappname_string) + " v" +versionName);


	}

		@Override
		public void onBackPressed() {
			Intent intent = new Intent(aboutus_activity.this, home_activity.class);
			startActivity(intent);
			//super.onBackPressed();
		}
}
	
	