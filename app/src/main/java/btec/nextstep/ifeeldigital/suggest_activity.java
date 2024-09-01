
package btec.nextstep.ifeeldigital;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.TextView;

import com.daimajia.androidanimations.library.Techniques;
import com.daimajia.androidanimations.library.YoYo;
import com.google.firebase.analytics.FirebaseAnalytics;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class suggest_activity extends Activity {

	private TextView lbTitle;
	@Override
	public void onCreate(Bundle savedInstanceState) {

		super.onCreate(savedInstanceState);
		setContentView(R.layout.rs_suggest);

		FirebaseAnalytics.getInstance(this);
		Bundle bundle = getIntent().getExtras();
		String suggest = bundle.getString("suggest");

		lbTitle = findViewById(R.id.lbloikhuyen);
		ListView mListView = (ListView)findViewById(R.id.list_items);
		//ListAdapter listAdapter = new ListAdapter(this, getListItemData());
		ResultClass result = new ResultClass(this, lbTitle, suggest);
		mListView.setAdapter(result.createUI());
		//Effect load
		YoYo.with(Techniques.Landing).duration(1000).repeat(0).playOn(findViewById(R.id.list_items));


	}

		@Override
		public void onBackPressed() {
			super.onBackPressed();
		}
}
	
	