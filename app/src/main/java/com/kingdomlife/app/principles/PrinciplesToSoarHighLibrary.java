
package com.kingdomlife.app.principles;

import java.util.ArrayList;
import java.util.List;

public final class PrinciplesToSoarHighLibrary {

    public static final class Chapter {
        public final String title;
        public final String subtitle;
        public final List<String> pages;

        public Chapter(String title, String subtitle, List<String> pages) {
            this.title = title;
            this.subtitle = subtitle;
            this.pages = pages;
        }
    }
    
public static Chapter getIntroduction() {
    return new Chapter(
            PrinciplesToSoarHighIntroduction.TITLE,
            PrinciplesToSoarHighIntroduction.SUBTITLE,
            PrinciplesToSoarHighIntroduction.PAGES
    );
}
    

    public static List<Chapter> getChapters() {
        List<Chapter> chapters = new ArrayList<>();

        chapters.add(new Chapter(
                Chapter01PrincipleOfVision.TITLE,
                Chapter01PrincipleOfVision.SUBTITLE,
                Chapter01PrincipleOfVision.PAGES
        ));

        chapters.add(new Chapter(
                Chapter02PrincipleOfFocus.TITLE,
                Chapter02PrincipleOfFocus.SUBTITLE,
                Chapter02PrincipleOfFocus.PAGES
        ));

        chapters.add(new Chapter(
                Chapter03PrincipleOfPreparation.TITLE,
                Chapter03PrincipleOfPreparation.SUBTITLE,
                Chapter03PrincipleOfPreparation.PAGES
        ));

        chapters.add(new Chapter(
                Chapter04PrincipleOfPatience.TITLE,
                Chapter04PrincipleOfPatience.SUBTITLE,
                Chapter04PrincipleOfPatience.PAGES
        ));

        chapters.add(new Chapter(
                Chapter05PrincipleOfCourage.TITLE,
                Chapter05PrincipleOfCourage.SUBTITLE,
                Chapter05PrincipleOfCourage.PAGES
        ));

        chapters.add(new Chapter(
                Chapter06PrincipleOfIndependence.TITLE,
                Chapter06PrincipleOfIndependence.SUBTITLE,
                Chapter06PrincipleOfIndependence.PAGES
        ));

        chapters.add(new Chapter(
                Chapter07PrincipleOfRenewal.TITLE,
                Chapter07PrincipleOfRenewal.SUBTITLE,
                Chapter07PrincipleOfRenewal.PAGES
        ));

        return chapters;
    }

    private PrinciplesToSoarHighLibrary() {
        // Prevent instantiation.
    }
                     }
          
