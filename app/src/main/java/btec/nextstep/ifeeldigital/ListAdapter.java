package btec.nextstep.ifeeldigital;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.List;

public class ListAdapter extends BaseAdapter {

    private LayoutInflater lInflater;
    private List<ItemObjects> listStorage;

    public ListAdapter(Context context, List<ItemObjects> customizedListView) {
        lInflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        listStorage = customizedListView;
    }

    @Override
    public int getCount() {
        return listStorage.size();
    }

    @Override
    public Object getItem(int position) {
        return listStorage.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        ViewHolder listViewHolder;
        if (convertView == null) {
            listViewHolder = new ViewHolder();
            convertView = lInflater.inflate(R.layout.items_list, parent, false);

            listViewHolder.title = (TextView) convertView.findViewById(R.id.items_title);
            listViewHolder.content = (TextView) convertView.findViewById(R.id.items_content);

            convertView.setTag(listViewHolder);
        } else {
            listViewHolder = (ViewHolder) convertView.getTag();
        }
        listViewHolder.title.setText(listStorage.get(position).getTitle());
        listViewHolder.content.setText(listStorage.get(position).getContent());

        return convertView;
    }

    static class ViewHolder {

        TextView title;
        TextView content;

    }
}

