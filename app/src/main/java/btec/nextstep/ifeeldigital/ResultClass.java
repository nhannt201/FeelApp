package btec.nextstep.ifeeldigital;

import android.content.Context;
import android.content.res.Resources;
import android.widget.ListView;
import android.widget.TextView;

import com.google.firebase.analytics.FirebaseAnalytics;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ResultClass {
    public TextView lbTitle;
    public  Context context;
    public Resources res;
    public String title;
    public String type_rs;
    public ResultClass(Context context, TextView lbTitle, String type_rs) {
        this.lbTitle = lbTitle;
        this.context = context;
        this.type_rs = type_rs;
        res = context.getResources();
        title = res.getString(R.string.lbloikhuyen_string);

    }

    public ListAdapter createUI() {
        ListAdapter listAdapter = new ListAdapter(context, selectList(type_rs));
        return listAdapter;
    }

    public List selectList(String slc) {
       switch (slc) {
           case "lamdep":
               return getListLamDep();
           case "taichinh":
               return getListTaiChinh();
           case "hoctap":
               return  getListHocTap();
           case "suckhoe":
               return getListSucKhoe();
           case "buon":
               return getListBuon();
           case "cuocsong":
               return getListCuocsong();
           case "tinhyeu":
               return getListTinhYeu();
           default:
               return getListBuon();
       }
    }


    private List getListCuocsong() {
        lbTitle.setText(res.getText(R.string.lbCuocSong));
        List<ItemObjects> listViewItems = new ArrayList<ItemObjects>();
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS1)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS2)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS3)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS4)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS5)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS6)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS7)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS8)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS9)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS10)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS11)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS12)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS13)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS14)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS15)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS16)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS17)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS18)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS19)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS20)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS21)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS22)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS23)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS24)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS25)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS26)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS27)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS28)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS29)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS30)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS31)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS32)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS33)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS34)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS35)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS36)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS37)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS38)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS39)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS40)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS41)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS42)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS43)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbCS44)));

        Collections.shuffle(listViewItems);

        return listViewItems;
    }

    private List getListBuon() {
        lbTitle.setText(res.getText(R.string.lbBuon));
        List<ItemObjects> listViewItems = new ArrayList<ItemObjects>();
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbB1)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbB2)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbB3)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbB4)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbB5)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbB6)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbB7)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbB8)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbB9)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbB10)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbB11)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbB12)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbB13)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbB14)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbB15)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbB16)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbB17)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbB18)));

        Collections.shuffle(listViewItems);

        return listViewItems;
    }

    private List getListHocTap() {
        lbTitle.setText(res.getText(R.string.lbHoctap));
        List<ItemObjects> listViewItems = new ArrayList<ItemObjects>();
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbHT1)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbHT2)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbHT3)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbHT4)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbHT5)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbHT6)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbHT7)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbHT8)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbHT9)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbHT10)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbHT11)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbHT12)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbHT13)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbHT14)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbHT15)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbHT16)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbHT17)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbHT18)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbHT19)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbHT20)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbHT21)));

        Collections.shuffle(listViewItems);

        return listViewItems;
    }

    private List getListLamDep() {
        lbTitle.setText(res.getText(R.string.lbLamdep));
        List<ItemObjects> listViewItems = new ArrayList<ItemObjects>();
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbLD1)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbLD2)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbLD3)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbLD4)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbLD5)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbLD6)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbLD7)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbLD8)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbLD9)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbLD10)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbLD11)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbLD12)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbLD13)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbLD14)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbLD15)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbLD16)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbLD17)));

        Collections.shuffle(listViewItems);

        return listViewItems;
    }

    private List getListSucKhoe() {
        lbTitle.setText(res.getText(R.string.lbSuckhoe));
        List<ItemObjects> listViewItems = new ArrayList<ItemObjects>();
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbSK1)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbSK2)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbSK3)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbSK4)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbSK5)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbSK6)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbSK7)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbSK8)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbSK9)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbSK10)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbSK11)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbSK12)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbSK13)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbSK14)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbSK15)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbSK16)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbSK17)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbSK18)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbSK19)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbSK20)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbSK21)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbSK22)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbSK23)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbSK24)));

        Collections.shuffle(listViewItems);

        return listViewItems;
    }

    private List getListTaiChinh() {
        lbTitle.setText(res.getText(R.string.lbTaiChinh));
        List<ItemObjects> listViewItems = new ArrayList<ItemObjects>();
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTC1)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTC2)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTC3)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTC4)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTC5)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTC6)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTC7)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTC8)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTC9)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTC10)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTC11)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTC12)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTC13)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTC14)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTC15)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTC16)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTC17)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTC18)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTC19)));

        Collections.shuffle(listViewItems);

        return listViewItems;
    }

    private List getListTinhYeu() {
        lbTitle.setText(res.getText(R.string.lbTinhYeu));
        List<ItemObjects> listViewItems = new ArrayList<ItemObjects>();
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY1)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY2)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY3)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY4)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY5)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY6)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY7)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY8)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY9)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY10)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY11)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY12)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY13)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY14)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY15)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY16)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY17)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY18)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY19)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY20)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY21)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY22)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY23)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY24)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY25)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY26)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY27)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY28)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY29)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY30)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY31)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY32)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY33)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY34)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY35)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY36)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY37)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY38)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY39)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY40)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY41)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY42)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY43)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY44)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY45)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY46)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY47)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY48)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY49)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY50)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY51)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY52)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY53)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY54)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY55)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY56)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY57)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY58)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY59)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY60)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY61)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY62)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY63)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY64)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY65)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY66)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY67)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY68)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY69)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY70)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY71)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY72)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY73)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY74)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY75)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY76)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY77)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY78)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY79)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY80)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY81)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY82)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY83)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY84)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY85)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY86)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY87)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY88)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY89)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY90)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY91)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY92)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY93)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY94)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY95)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY96)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY97)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY98)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY99)));
        listViewItems.add(new ItemObjects(title, res.getString(R.string.lbTY100)));

        Collections.shuffle(listViewItems);

        return listViewItems;
    }

}
