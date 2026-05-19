package com.collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

class Reel {
    private String name;
    private boolean isPosted;
    private int views;

    // Constructor
    public Reel(String name, boolean isPosted, int views) {
        this.name = name;
        this.isPosted = isPosted;
        this.views = views;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isPosted() {
        return isPosted;
    }

    public void setPosted(boolean posted) {
        isPosted = posted;
    }

    public int getViews() {
        return views;
    }

    public void setViews(int views) {
        this.views = views;
    }
}

class Instagram {
    private List<Reel> reels;

    // Constructor
    public Instagram(List<Reel> reels) {
        this.reels = reels;
    }

    public String viewReel(String name, boolean posted) {
        if (!posted) {
            throw new IllegalStateException();
        }

        Reel present = null;
        for (Reel r : reels) {
            if (r.getName().equals(name)) {
                present = r;
                break;
            }
        }

        if (present == null) {
            return "Not present";
        }
        if (!present.isPosted()) {
            return "Not posted yet";
        } else {
            return present.getViews() + " views";
        }
    }

    public String deleteReel(String name, boolean posted) {
        if (!posted) {
            throw new IllegalStateException();
        }

        Iterator<Reel> iterator = reels.iterator();
        while (iterator.hasNext()) {
            Reel r = iterator.next();
            if (r.getName().equals(name)) {
                iterator.remove();
                return "Deleted";
            }
        }
        return "Not present";

    }

    public static void main(String[] args) {
        List<Reel> reels = new ArrayList<>();
        reels.add(new Reel("kacha Badam", true, 100));
        reels.add(new Reel("rahgir new song", true, 200));

        reels.add(new Reel("bhagyalaxmi", true, 300));
      


        Instagram insta = new Instagram(reels);

        String vr1 = insta.viewReel("kacha Badam", true);
        System.out.println(vr1);  

        String vr = insta.deleteReel("kacha Badam", true);
        System.out.println(vr);  // deleted

       
        String vr2 = insta.viewReel("bhagyalaxmi", false);
        System.out.println(vr2);  // Not posted yet
    }
}
