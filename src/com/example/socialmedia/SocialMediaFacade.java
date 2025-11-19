package com.example.socialmedia;

public class SocialMediaFacade implements MediaFacade, TextFacade {

    private Facebook facebook;
    private Instagram instagram;
    private TikTok tiktok;

    private Twitter twitter;
    private WhatsApp whatsapp;
    private Slack slack;

    public SocialMediaFacade() {
        this.facebook = new Facebook();
        this.instagram = new Instagram();
        this.tiktok = new TikTok();

        this.twitter = new Twitter();
        this.whatsapp = new WhatsApp();
        this.slack = new Slack();
    }

    @Override
    public void postMediaBase(String message) {
        facebook.post(message);
        instagram.post(message);
        tiktok.post(message);
    }

    @Override
    public void postTextBase(String message) {
        twitter.post(message);
        whatsapp.post(message);
        slack.post(message);
    }
}
