package jp.co.example.taitter.util;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

import jp.co.example.taitter.entity.UserAndPost;

public class Utility {

    //現在時間との差を取得
    public List<UserAndPost> acquisitionElapsed(List<UserAndPost> list) {
        List<UserAndPost> anoList = list;
        LocalDateTime now = LocalDateTime.now();// 現在日時

        for (int i = 0; i < anoList.size(); i++) {
            Duration duration = Duration.between(anoList.get(i).getPostTime(), now);// Durationで時間、分、秒の差を取得できる
            String elapsed;// 結果取得用

            if (duration.toSeconds() < 60) {// 秒数の取得
                elapsed = duration.toSeconds() + "s";
            } else if (duration.toMinutes() < 60) {// 分の取得
                elapsed = duration.toMinutes() + "m";
            } else if (duration.toHours() < 24) {// 時間の取得
                elapsed = duration.toHours() + "h";
            } else {// 日の取得
                elapsed = duration.toDays() + "d";
            }
            anoList.get(i).setElapsed(elapsed);
        }
        return anoList;
    }
}
