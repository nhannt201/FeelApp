package btec.nextstep.ifeeldigital;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.net.MalformedURLException;
import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

class JsonTasks {

    public ProgressDialog pd;
    public Context context;
    public String message;
    public  String emotion_ana = "https://emoapp-api.azurewebsites.net/uploadgetresults?input=";
    public  String emotion_sug = "https://emoapp-api.azurewebsites.net/getsuggest?input=";
    public Integer type;
    public  String input;

    public JsonTasks(Context context, String input, Integer type) {
        this.context = context;
        this.type = type;
        this.input = input;
        if (type == 0) {
            message = context.getString(R.string.lbAnaGet);
            new JsonTask().execute(emotion_ana + input);
        }
        if (type == 1) {
            message = context.getString(R.string.lbSugGet);
            new JsonTask().execute(emotion_sug + input);
        }

    }

    private void nextStep(String result) {
        if (type == 0) { //Phan tich cam xuc
            Intent intent = new Intent(context, result_activity.class);
            intent.putExtra("results", result);
            intent.putExtra("input_move", input);
            context.startActivity(intent);
        } else if(type == 1) { //Nhan loi khuyen lien quan
            try {
                JSONObject obj = new JSONObject(result);
                String label = obj.getString("suggest");
                Intent intent = new Intent(context, suggest_activity.class);
                intent.putExtra("suggest", label);
                context.startActivity(intent);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    private class JsonTask extends AsyncTask<String, String, String> {

        protected void onPreExecute() {
            super.onPreExecute();

            pd = new ProgressDialog(context);
            pd.setMessage(message);
            pd.setCancelable(false);
            pd.show();
        }

        protected String doInBackground(String... params) {


            try {
                OkHttpClient client = new OkHttpClient();
                client = new OkHttpClient.Builder()
                        .connectTimeout(60, TimeUnit.SECONDS)
                        .writeTimeout(60, TimeUnit.SECONDS)
                        .readTimeout(60, TimeUnit.SECONDS)
                        .build();
                Request request = new Request.Builder()
                        .url(params[0])
                        .build();
                Response responses = null;
                responses = client.newCall(request).execute();

                return responses.body().string();


            } catch (MalformedURLException e) {
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
            }
            return null;
        }

        @Override
        protected void onPostExecute(String result) {
            super.onPostExecute(result);
            if (pd.isShowing()) {
                pd.dismiss();
            }

            nextStep(result);


        }



    }
}
