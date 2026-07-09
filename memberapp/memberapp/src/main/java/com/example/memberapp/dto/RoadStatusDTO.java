package com.example.memberapp.dto;
// 道路状況を画面へ渡すためのDTO
public class RoadStatusDTO {

       private String roadName;
       
       private double latitude;
       private double longitude;
       
       private String regulation;
       private String place;
       private String period;
       private String reason;
       private String note;


    
    // 道路名を取得する
    public String getRoadName(){
        return roadName;
    }


    // 道路名を設定する
    public void setRoadName(String roadName){
        this.roadName = roadName;
    }


    // 緯度を取得する
    public double getLatitude(){
        return latitude;
    }


    // 緯度を設定する
    public void setLatitude(double latitude){
        this.latitude = latitude;
    }


    // 経度を取得する
    public double getLongitude(){
        return longitude;
    }


    // 経度を設定する
    public void setLongitude(double longitude){
        this.longitude = longitude;
    }

    //規制の種類
    public String getRegulation() {
    return regulation;
    }
    
    public void setRegulation(String regulation) {
    this.regulation = regulation;
    }

    //場所
    public String getPlace() {
    return place;
    }
    
    public void setPlace(String place) {
    this.place = place;
    }

    //期間
    public String getPeriod() {
    return period;
    }
    
    public void setPeriod(String period) {
    this.period = period;
    }
    
    //規制理由
    public String getReason() {
    return reason;
    }
    
    public void setReason(String reason) {
    this.reason = reason;
    }

    //備考欄
    public String getNote() {
    return note;
    }
    
    public void setNote(String note) {
    this.note = note;
    }
}