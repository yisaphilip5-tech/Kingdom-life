
package com.kingdomlife.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class BibleBookIntroductionActivity extends Activity {

    private LinearLayout page;

    private final int PURPLE = Color.rgb(30, 24, 55);
    private final int GOLD = Color.rgb(184, 134, 11);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        String book = getIntent().getStringExtra("book_name");

        if (book == null) {
            book = "Genesis";
        }

        createPage(book);
    }

    private void createPage(String book) {

        ScrollView scrollView = new ScrollView(this);
        scrollView.setFillViewport(true);
        scrollView.setBackgroundColor(Color.WHITE);

        page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(18, 10, 18, 30);
        page.setBackgroundColor(Color.WHITE);

        scrollView.addView(page);

        setContentView(scrollView);

        // BACK BUTTON
        Button backButton = new Button(this);
        backButton.setText("← Back to Chapters");
        backButton.setAllCaps(false);
        backButton.setTextColor(PURPLE);
        backButton.setBackgroundColor(Color.TRANSPARENT);
        backButton.setGravity(Gravity.LEFT | Gravity.CENTER_VERTICAL);

        backButton.setOnClickListener(v -> finish());

        page.addView(backButton);

        // TITLE
        TextView title = new TextView(this);
        title.setText("📖 Introduction to " + book);
        title.setTextSize(24);
        title.setTypeface(null, Typeface.BOLD);
        title.setTextColor(PURPLE);
        title.setPadding(0, 15, 0, 20);

        page.addView(title);

        if ("Genesis".equals(book)) {
            showGenesisIntroduction();
        } else {
            addSection(
                    "Introduction Coming Soon",
                    "The introduction for " + book +
                    " is being prepared."
            );
        }
    }

    private void addSection(String heading, String description) {

        TextView headingView = new TextView(this);
        headingView.setText(heading);
        headingView.setTextSize(19);
        headingView.setTypeface(null, Typeface.BOLD);
        headingView.setTextColor(PURPLE);
        headingView.setPadding(0, 20, 0, 8);

        page.addView(headingView);

        View goldLine = new View(this);
        goldLine.setBackgroundColor(GOLD);

        LinearLayout.LayoutParams lineParams =
                new LinearLayout.LayoutParams(
                        55,
                        3
                );

        lineParams.bottomMargin = 10;
        page.addView(goldLine, lineParams);

        TextView body = new TextView(this);
        body.setText(description);
        body.setTextSize(16);
        body.setTextColor(Color.rgb(35, 35, 35));
        body.setLineSpacing(5, 1.0f);
        body.setPadding(0, 0, 0, 10);

        page.addView(body);
    }

    private void showGenesisIntroduction() {

        addSection(
                "1. Historical Background and Setting",
                "Genesis is the first book of the Bible and " +
                "the foundation of the biblical story. Its name " +
                "means beginning or origin.\n\n" +

                "It begins with the creation of the heavens " +
                "and the earth, the formation of humanity and " +
                "the beginning of human relationships with God. " +
                "The narrative later focuses on four major " +
                "patriarchs: Abraham, Isaac, Jacob and Joseph.\n\n" +

                "Its geographical settings include Mesopotamia, " +
                "Canaan and Egypt."
        );

        addSection(
                "2. Main Characters",
                "• Adam and Eve: The first man and woman in " +
                "the creation account.\n\n" +

                "• Noah: The central figure in the Flood narrative.\n\n" +

                "• Abraham: The recipient of God's covenant promises.\n\n" +

                "• Sarah: Abraham's wife and mother of Isaac.\n\n" +

                "• Isaac: Son of Abraham and father of Jacob and Esau.\n\n" +

                "• Jacob: Father of the twelve sons associated " +
                "with the tribes of Israel.\n\n" +

                "• Joseph: Jacob's son whose experiences bring " +
                "the family into Egypt.\n\n" +

                "Other important figures include Cain, Abel, Lot, " +
                "Hagar, Rebekah, Esau, Leah, Rachel and Judah."
        );

        addSection(
                "3. The Events and Narratives of Genesis",

                "CREATION AND THE BEGINNING OF HUMANITY " +
                "(Chapters 1–2)\n\n" +

                "God creates the heavens and the earth, fills " +
                "the earth with living creatures and creates " +
                "humanity. Adam and Eve are placed in the " +
                "Garden of Eden.\n\n" +

                "THE FALL AND EARLY GENERATIONS (Chapters 3–5)\n\n" +

                "Adam and Eve disobey God and are sent out of " +
                "Eden. Their family grows, but conflict and sin " +
                "spread among humanity, including the death of Abel.\n\n" +

                "NOAH AND THE FLOOD (Chapters 6–10)\n\n" +

                "As human wickedness increases, God brings the " +
                "Flood. Noah, his family and the animals in the " +
                "ark survive. After the Flood, God establishes " +
                "a covenant with Noah.\n\n" +

                "THE TOWER OF BABEL (Chapter 11)\n\n" +

                "Humanity attempts to build a great city and tower. " +
                "God confuses their language, scattering them " +
                "across the earth.\n\n" +

                "ABRAHAM AND GOD'S PROMISE (Chapters 12–25)\n\n" +

                "God calls Abraham to leave his homeland and " +
                "promises to make him a great nation. His journey " +
                "includes his relationship with Lot, the covenant, " +
                "the birth of Isaac and the test of his faith.\n\n" +

                "ISAAC AND JACOB (Chapters 21–36)\n\n" +

                "Isaac continues the family line. His sons Jacob " +
                "and Esau experience conflict over the birthright " +
                "and blessing. Jacob later encounters God, marries " +
                "Leah and Rachel, and becomes the father of " +
                "twelve sons.\n\n" +

                "JOSEPH AND THE SETTLEMENT IN EGYPT (Chapters 37–50)\n\n" +

                "Joseph is sold into slavery by his brothers and " +
                "taken to Egypt. Through God's providence, he " +
                "rises to authority under Pharaoh. During a famine, " +
                "his brothers come to Egypt for food. Joseph " +
                "reveals his identity, forgives them and brings " +
                "his family to Egypt."
        );

        addSection(
                "4. Main Themes and Spiritual Lessons",

                "• God as Creator: Everything begins with God.\n\n" +

                "• Faith and obedience: Abraham's journey " +
                "demonstrates trust in God's promises.\n\n" +

                "• Sin and its consequences: Human disobedience " +
                "affects humanity's relationship with God.\n\n" +

                "• Covenant and promises: God's promises to " +
                "Abraham become central to the biblical story.\n\n" +

                "• Forgiveness: Joseph's reconciliation with " +
                "his brothers demonstrates forgiveness.\n\n" +

                "• God's providence: God works through difficult " +
                "circumstances to accomplish His purposes."
        );

        addSection(
                "5. What to Understand Before Reading",

                "Genesis reveals the beginnings of creation, " +
                "humanity, sin, nations and God's covenant " +
                "relationship with His people.\n\n" +

                "Its events establish the foundation for " +
                "understanding the rest of the Bible, particularly " +
                "the story of Israel in Exodus."
        );
    }
          }
