package com.example.periodtrackerforbubs;

public class EmotionEntry{
    private long id;
    private String emotion;
    private long timestamp;
    public EmotionEntry(long id, String emotion, long timestamp){
        this.id = id;
        this.emotion = emotion;
        this.timestamp= timestamp;
    }
    public long getId(){
        return id;
    }
    public String getEmotion(){
        return emotion;
    }
    public long getTimestamp(){
        return timestamp;
    }

}

