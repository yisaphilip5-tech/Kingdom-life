
package com.kingdomlife.app;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.content.SharedPreferences;
import java.util.Calendar;
import android.widget.ScrollView;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.HorizontalScrollView;
import android.widget.TextView;

public class VideoSermonsActivity extends Activity {

    private LinearLayout content;
    private GridLayout teachingGrid;

    private final int PURPLE = Color.rgb(45, 30, 75);
    private final int GOLD = Color.rgb(184, 134, 11);
    private final int DARK_TEXT = Color.rgb(35, 30, 45);
        private final String[] topics = {
            "Faith",
            "Prayer and Intercession",
            "The Holy Spirit",
            "Spiritual Growth",
            "Purpose and Destiny",
            "The Word of God",
            "Kingdom Principles",
            "Worship"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scrollView = new ScrollView(this);

        content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(dp(20), dp(15), dp(20), dp(25));

        scrollView.addView(content);
        setContentView(scrollView);

applyKingdomBackground();

showVideoSermonCategories();
    }
    private void applyKingdomBackground() {

    SharedPreferences prefs = getSharedPreferences(
            "KingdomLifeDisplayPrefs",
            MODE_PRIVATE
    );

    String mode = prefs.getString("displayMode", "AUTO");

    boolean isNight;

    if (mode.equals("NIGHT")) {
        isNight = true;
    } else if (mode.equals("DAY")) {
        isNight = false;
    } else {
        int hour = Calendar.getInstance()
                .get(Calendar.HOUR_OF_DAY);

        isNight = hour < 6 || hour >= 18;
    }

    content.setBackgroundResource(
            isNight
                    ? R.drawable.kingdom_night_bg
                    : R.drawable.kingdom_home_bg
    );
    }

    private void showVideoSermonCategories() {

        content.removeAllViews();

        ImageButton backButton = new ImageButton(this);
        backButton.setImageResource(
                android.R.drawable.ic_media_previous
        );
        backButton.setBackgroundColor(Color.TRANSPARENT);
        backButton.setContentDescription("Back");
        backButton.setOnClickListener(v -> finish());

        content.addView(backButton,
                new LinearLayout.LayoutParams(dp(60), dp(60)));

        TextView title = new TextView(this);
        title.setText("Video Sermons");
        title.setTextSize(27);
        title.setTextColor(PURPLE);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, dp(20), 0, dp(10));
        content.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText(
                "Explore video teachings from ministries and preachers."
        );
        subtitle.setTextSize(15);
        subtitle.setTextColor(DARK_TEXT);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(dp(10), 0, dp(10), dp(30));
        content.addView(subtitle);
LinearLayout categoryColumn = new LinearLayout(this);
categoryColumn.setOrientation(LinearLayout.VERTICAL);
categoryColumn.setPadding(dp(12), dp(10), dp(12), dp(20));

for (String topic : topics) {

    Button categoryButton = new Button(this);
    categoryButton.setText(topic);
    categoryButton.setTextSize(15);
    categoryButton.setAllCaps(false);
    categoryButton.setTextColor(Color.WHITE);
    categoryButton.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(PURPLE)
    );

    LinearLayout.LayoutParams buttonParams =
            new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    dp(55)
            );

    buttonParams.setMargins(0, 0, 0, dp(12));

    categoryColumn.addView(categoryButton, buttonParams);

    categoryButton.setOnClickListener(v ->
            showTopicTeachings(topic)
    );
}

content.addView(categoryColumn);
                
    }
    private void showTopicTeachings(String topic) {

    content.removeAllViews();
        teachingGrid = null;

    ImageButton backButton = new ImageButton(this);
    backButton.setImageResource(
            android.R.drawable.ic_media_previous
    );
    backButton.setBackgroundColor(Color.TRANSPARENT);
    backButton.setContentDescription("Back");
    backButton.setOnClickListener(v ->
            showVideoSermonCategories()
    );

    content.addView(
            backButton,
            new LinearLayout.LayoutParams(dp(60), dp(60))
    );

    TextView title = new TextView(this);
    title.setText(topic);
    title.setTextSize(25);
    title.setTextColor(PURPLE);
    title.setTypeface(null, Typeface.BOLD);
    title.setPadding(0, dp(20), 0, dp(20));

    
content.addView(title);

if (topic.equals("Faith")) {

    addTeachingCard(
            "The Faith That Works",
            "Apostle Joshua Selman",
            "q1nyhddr2k0"
    );

    addTeachingCard(
            "Living in Faith",
            "Apostle Michael Orokpo",
            "A5j4yuTj4OE"
    );

    addTeachingCard(
            "Faith is a Risk. But It's a Risk Worth Taking",
            "Apostle Arome Osayi",
            "Ng3NyG3j4HE"
    );

    addTeachingCard(
            "Faith Facilitate Fulfilment of Prophecy",
            "Bishop David Oyedepo",
            "v7byzDKx4-Y"
    );

    addTeachingCard(
            "Balancing Emotions and Faith: The Role of God's Word in Decision Making",
            "Pastor Jerry Eze",
            "5uD99eVmbnM"
    );

} else if (topic.equals("Prayer and Intercession")) {

    addTeachingCard(
            "Effective Prayer Dynamics (James 5:16)",
            "Apostle Joshua Selman",
            "3dlKIjEyzcs"
    );

    addTeachingCard(
            "How to Pray Until Heaven Responds",
            "Apostle Michael Orokpo",
            "KzfuB0-9jsI"
    );

    addTeachingCard(
            "The Secret Power of Persistent Prayer",
            "Apostle Arome Osayi",
            "CgwZ37DEul0"
    );

    addTeachingCard(
            "Unleashing the Power of a New Beginning",
            "Pastor Jerry Eze",
            "H50UjBaVVRg"
    );

    addTeachingCard(
            "How Can You Sustain a Fervent Prayer Life?",
            "Bishop David Oyedepo",
            "P-luIHxLwOo"
    );


} else if (topic.equals("The Holy Spirit")) {

    addTeachingCard(
            "The Holy Spirit Part 1: The Person of the Spirit",
            "Apostle Joshua Selman",
            "KaivCAaVc14"
    );

    addTeachingCard(
            "How to Walk with the Holy Spirit",
            "Apostle Michael Orokpo",
            "kuc8JbWcAeA"
    );

    addTeachingCard(
            "Spiritual Alignment: How to Recognize God, Hear the Holy Spirit and Walk With God",
            "Apostle Arome Osayi",
            "scNJvOyzHZU"
    );

    addTeachingCard(
            "The Power of the Holy Ghost",
            "Pastor Jerry Eze",
            "9ZM_FEbtrEo"
    );

    addTeachingCard(
            "The Ministry of the Holy Spirit",
            "Bishop David Oyedepo",
            "9chX3UNkbJ0"
    );
    
} else if (topic.equals("Spiritual Growth")) {

    addTeachingCard(
            "Spiritual Growth",
            "Apostle Joshua Selman",
            "u1lxYnTjOiI"
    );

    addTeachingCard(
            "Why Many Christians Remain Spiritually Immature",
            "Apostle Michael Orokpo",
            "OL1NkRcwBJA"
    );

    addTeachingCard(
            "Growing Up in God: The Salvation of Your Soul",
            "Apostle Arome Osayi",
            "RmwJQKsQQMg"
    );

    addTeachingCard(
            "From Glory to Glory - Communion Service",
            "Pastor Jerry Eze",
            "5bLs_GO-2ts"
    );

    addTeachingCard(
            "How To Build Your Spiritual Life From Scratch",
            "Bishop David Oyedepo",
            "Mkf1GNNPQjs"
    );
    } else if (topic.equals("Purpose and Destiny")) {

    addTeachingCard(
            "Maximising Destiny (Identity, Purpose and Meaning)",
            "Apostle Joshua Selman",
            "WU0AXqlR1R0"
    );

    addTeachingCard(
            "Nobody Rises By Luck: You Must Fight for Your Destiny",
            "Apostle Michael Orokpo",
            "K7kJ6ys940Y"
    );

    addTeachingCard(
            "How to Stop Inconsistency in Your Walk with God and Break into Your Destiny",
            "Apostle Arome Osayi",
            "cGknvJA2Tcc"
    );

    addTeachingCard(
            "Understanding Your Purpose - Impact 2022",
            "Pastor Jerry Eze",
            "tEKVuF3n-ws"
    );

    addTeachingCard(
            "Stop Playing the Boss: A Message on Self-Discipline and Destiny",
            "Bishop David Oyedepo",
            "StV-6ogltXY"
    );
    } else if (topic.equals("The Word of God")) {

    addTeachingCard(
            "The Word of God",
            "Apostle Joshua Selman",
            "sGm4ehsBN2Y"
    );

    addTeachingCard(
            "Living Epistles 1",
            "Apostle Michael Orokpo",
            "z7lmfoX4XEY"
    );

    addTeachingCard(
            "The Power of a Proceeding Word",
            "Apostle Arome Osayi",
            "uhp_1VzRjEg"
    );

    addTeachingCard(
            "His Word Did Not Fail - Sunday Service",
            "Pastor Jerry Eze",
            "kfCaX4Ruvrk"
    );

    addTeachingCard(
            "Understanding the Turnaround Power of the Word",
            "Bishop David Oyedepo",
            "MgVUaAwfIf0"
    );
    
} else if (topic.equals("Kingdom Principles")) {

    addTeachingCard(
            "The Laws of Dominion: Biblical Principles for Walking in Kingdom Authority",
            "Apostle Joshua Selman",
            "brTLsO-E2Lo"
    );

    addTeachingCard(
            "The True Measure of Greatness in the Kingdom",
            "Apostle Arome Osayi",
            "_rIruSgalfM"
    );

    addTeachingCard(
            "Don't Serve God Blindly - Understand This Principle First",
            "Bishop David Oyedepo",
            "5fJ03zkleec"
    );
    
} else if (topic.equals("Worship")) {

    addTeachingCard(
            "Worship Session with Apostle Joshua Selman",
            "Apostle Joshua Selman",
            "T9l8mNwxAZQ"
    );

    addTeachingCard(
            "Benefits of Worship",
            "Apostle Michael Orokpo",
            "bGKtaJgJidY"
    );

    addTeachingCard(
            "The Technology of True Worship",
            "Apostle Arome Osayi",
            "a25uWsswfIo"
    );

    addTeachingCard(
            "God of Wonders - Sunday Service",
            "Pastor Jerry Eze",
            "wxtyFVZmjfY"
    );

    addTeachingCard(
            "70th Birthday Celebration - Praise Night, Day 1",
            "Bishop David Oyedepo",
            "PAI1a-0VbKc"
    );
    
        

} else {

    TextView message = new TextView(this);
    message.setText(
            "Featured teachings for this topic will appear here."
    );
    message.setTextSize(15);
    message.setTextColor(Color.WHITE);

    content.addView(message);
}
        
}
    
private void addTeachingCard(
        String teachingTitle,
        String preacher,
        String videoId
) {

    // Create the grid the first time a card is added
    if (teachingGrid == null) {
        teachingGrid = new GridLayout(this);
        teachingGrid.setColumnCount(2);
        teachingGrid.setUseDefaultMargins(false);

        content.addView(
                teachingGrid,
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                )
        );
    }

    LinearLayout card = new LinearLayout(this);
    card.setOrientation(LinearLayout.VERTICAL);
    card.setPadding(dp(8), dp(8), dp(8), dp(8));

    GradientDrawable background = new GradientDrawable();
    background.setColor(Color.WHITE);
    background.setCornerRadius(dp(14));
    background.setStroke(dp(2), GOLD);

    card.setBackground(background);
    card.setElevation(dp(4));

    WebView thumbnail = new WebView(this);
    thumbnail.setBackgroundColor(Color.WHITE);

    String html =
            "<html><body style='margin:0;padding:0;'>"
            + "<img src='https://img.youtube.com/vi/"
            + videoId
            + "/hqdefault.jpg' "
            + "style='width:100%;height:100%;object-fit:cover;'/>"
            + "</body></html>";

    thumbnail.loadDataWithBaseURL(
            "https://img.youtube.com/",
            html,
            "text/html",
            "UTF-8",
            null
    );

    card.addView(
            thumbnail,
            new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    dp(110)
            )
    );

    TextView title = new TextView(this);
    title.setText(teachingTitle);
    title.setTextSize(15);
    title.setTextColor(PURPLE);
    title.setTypeface(null, Typeface.BOLD);
    title.setPadding(0, dp(8), 0, dp(5));

    card.addView(title);

    TextView preacherName = new TextView(this);
    preacherName.setText(preacher);
    preacherName.setTextSize(12);
    preacherName.setTextColor(DARK_TEXT);

    card.addView(preacherName);

    TextView playButton = new TextView(this);
    playButton.setText("▶ Watch Teaching");
    playButton.setTextSize(12);
    playButton.setTextColor(PURPLE);
    playButton.setTypeface(null, Typeface.BOLD);
    playButton.setPadding(0, dp(8), 0, dp(4));

    card.addView(playButton);

    card.setOnClickListener(v ->
            openYouTube(
                    "https://www.youtube.com/watch?v=" + videoId
            )
    );

    GridLayout.LayoutParams params =
            new GridLayout.LayoutParams();

    params.width = 0;
    params.height = GridLayout.LayoutParams.WRAP_CONTENT;
    params.columnSpec =
            GridLayout.spec(GridLayout.UNDEFINED, 1f);

    params.setMargins(
            dp(5), dp(5), dp(5), dp(12)
    );

    teachingGrid.addView(card, params);
        }
    
    private void addCategory(
            String heading,
            String description,
            String url
    ) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(20), dp(20), dp(20), dp(20));

        GradientDrawable background = new GradientDrawable();
        background.setColor(Color.WHITE);
        background.setCornerRadius(dp(20));
        background.setStroke(dp(2), GOLD);

        card.setBackground(background);
        card.setElevation(dp(5));

        TextView title = new TextView(this);
        title.setText(heading);
        title.setTextSize(19);
        title.setTextColor(PURPLE);
        title.setTypeface(null, Typeface.BOLD);
        card.addView(title);

        TextView detail = new TextView(this);
        detail.setText(description);
        detail.setTextSize(14);
        detail.setTextColor(DARK_TEXT);
        detail.setPadding(0, dp(8), 0, dp(10));
        card.addView(detail);

        TextView button = new TextView(this);
        button.setText("▶  Open YouTube Channel");
        button.setTextSize(14);
        button.setTextColor(PURPLE);
        button.setTypeface(null, Typeface.BOLD);
        card.addView(button);

        card.setOnClickListener(v -> openYouTube(url));

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        params.setMargins(0, 0, 0, dp(18));
        content.addView(card, params);
    }

    private void openYouTube(String url) {

        Intent intent = new Intent(
                Intent.ACTION_VIEW,
                Uri.parse(url)
        );

        startActivity(intent);
    }

    private int dp(int value) {
        return (int) (value * getResources()
                .getDisplayMetrics().density + 0.5f);
    }
  }
