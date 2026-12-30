package com.musicsquare.android;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {
    private static final int INK = Color.rgb(28, 30, 35), MUTED = Color.rgb(133, 137, 145), ACCENT = Color.rgb(255, 72, 89), BG = Color.rgb(248, 248, 250);
    private LinearLayout root;
    private WebView web;
    private boolean webOpen = false;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.WHITE);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        showHome();
    }

    private TextView label(String text, int size, int color, boolean bold) {
        TextView v = new TextView(this); v.setText(text); v.setTextSize(size); v.setTextColor(color);
        if (bold) v.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return v;
    }
    private GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable(); d.setColor(color); d.setCornerRadius(radius); return d;
    }
    private void showHome() {
        webOpen = false;
        root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL); root.setBackgroundColor(BG);
        setContentView(root);
        ScrollView scroll = new ScrollView(this); scroll.setFillViewport(true);
        LinearLayout page = new LinearLayout(this); page.setPadding(22, 12, 22, 22); page.setOrientation(LinearLayout.VERTICAL);
        scroll.addView(page); root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));

        LinearLayout top = row();
        TextView logo = label("♫", 25, ACCENT, true); logo.setGravity(Gravity.CENTER); logo.setBackground(shape(Color.WHITE, 24));
        top.addView(logo, new LinearLayout.LayoutParams(46, 46));
        LinearLayout titleBox = new LinearLayout(this); titleBox.setPadding(12,0,0,0); titleBox.setOrientation(LinearLayout.VERTICAL);
        titleBox.addView(label("音乐广场", 21, INK, true)); titleBox.addView(label("MusicSquare · 随心听", 12, MUTED, false));
        top.addView(titleBox, new LinearLayout.LayoutParams(0,-2,1));
        TextView avatar = label("♪", 20, INK, true); avatar.setGravity(Gravity.CENTER); avatar.setBackground(shape(Color.WHITE, 24)); top.addView(avatar, new LinearLayout.LayoutParams(44,44));
        page.addView(top);

        TextView welcome = label("让喜欢的旋律\n现在就开始", 28, INK, true); welcome.setPadding(2,30,0,18); page.addView(welcome);
        LinearLayout search = row(); search.setGravity(Gravity.CENTER_VERTICAL); search.setPadding(16,0,8,0); search.setBackground(shape(Color.WHITE, 28));
        search.addView(label("⌕", 27, MUTED, false)); TextView hint=label("搜索歌曲、歌手或专辑",15,MUTED,false); LinearLayout.LayoutParams hp=new LinearLayout.LayoutParams(0,54,1); hp.leftMargin=10; search.addView(hint,hp);
        TextView go=label("搜索",14,Color.WHITE,true); go.setGravity(Gravity.CENTER); go.setBackground(shape(ACCENT,22)); search.addView(go,new LinearLayout.LayoutParams(68,40));
        search.setOnClickListener(v -> openMusic()); page.addView(search);

        LinearLayout chips=row(); chips.setPadding(0,14,0,24);
        String[] genres={"🎧 发现音乐","🎤 华语","🌙 睡前"};
        for(String s:genres){ TextView c=label(s,12,INK,true); c.setGravity(Gravity.CENTER); c.setPadding(13,10,13,10); c.setBackground(shape(Color.WHITE,20)); LinearLayout.LayoutParams cp=new LinearLayout.LayoutParams(-2,-2); cp.rightMargin=8; chips.addView(c,cp); c.setOnClickListener(v->openMusic()); }
        page.addView(chips);

        LinearLayout section=row(); section.setGravity(Gravity.CENTER_VERTICAL); section.addView(label("为你推荐",20,INK,true),new LinearLayout.LayoutParams(0,-2,1)); section.addView(label("更多  ›",13,MUTED,false)); page.addView(section);
        TextView banner=label("今日灵感\n把耳机戴上，去遇见下一首喜欢的歌。\n\n 立即探索   ›",16,Color.WHITE,true); banner.setPadding(20,20,20,20);
        GradientDrawable grad=new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{Color.rgb(255,119,130),Color.rgb(255,83,112),Color.rgb(156,105,205)}); grad.setCornerRadius(22); banner.setBackground(grad);
        LinearLayout.LayoutParams bp=new LinearLayout.LayoutParams(-1,178); bp.topMargin=14; page.addView(banner,bp); banner.setOnClickListener(v->openMusic());

        LinearLayout sec=row(); sec.setGravity(Gravity.CENTER_VERTICAL); sec.setPadding(0,24,0,12); sec.addView(label("热门歌单",20,INK,true),new LinearLayout.LayoutParams(0,-2,1)); sec.addView(label("本周精选",13,MUTED,false)); page.addView(sec);
        String[][] cards={{"☁","晚风轻轻吹","温柔华语 · 28首"},{"☀","元气补给站","活力节奏 · 32首"},{"🌌","夜色漫游","独处时刻 · 24首"}};
        for(String[] item:cards){ LinearLayout card=row(); card.setGravity(Gravity.CENTER_VERTICAL); card.setPadding(12,10,14,10); card.setBackground(shape(Color.WHITE,16));
            TextView cover=label(item[0],25,Color.WHITE,true); cover.setGravity(Gravity.CENTER); cover.setBackground(shape(item[1].equals("晚风轻轻吹")?Color.rgb(128,163,204):item[1].equals("元气补给站")?Color.rgb(247,178,102):Color.rgb(149,131,197),14)); card.addView(cover,new LinearLayout.LayoutParams(54,54));
            LinearLayout words=new LinearLayout(this); words.setOrientation(LinearLayout.VERTICAL); words.setPadding(12,0,0,0); words.addView(label(item[1],15,INK,true)); words.addView(label(item[2],12,MUTED,false)); card.addView(words,new LinearLayout.LayoutParams(0,-2,1)); card.addView(label("▶",15,ACCENT,true));
            LinearLayout.LayoutParams rp=new LinearLayout.LayoutParams(-1,-2); rp.bottomMargin=9; page.addView(card,rp); card.setOnClickListener(v->openMusic());
        }

        LinearLayout mini=row(); mini.setGravity(Gravity.CENTER_VERTICAL); mini.setPadding(15,8,16,8); mini.setBackground(shape(Color.WHITE,16));
        TextView mc=label("♫",22,ACCENT,true); mc.setGravity(Gravity.CENTER); mc.setBackground(shape(Color.rgb(255,233,235),12)); mini.addView(mc,new LinearLayout.LayoutParams(42,42));
        LinearLayout mt=new LinearLayout(this); mt.setOrientation(LinearLayout.VERTICAL); mt.setPadding(10,0,0,0); mt.addView(label("还没开始播放",13,INK,true)); mt.addView(label("去搜索，发现你的下一首",11,MUTED,false)); mini.addView(mt,new LinearLayout.LayoutParams(0,-2,1)); mini.addView(label("♡     ▶",18,INK,true)); root.addView(mini,new LinearLayout.LayoutParams(-1,60)); mini.setOnClickListener(v->openMusic());
        LinearLayout nav=row(); nav.setGravity(Gravity.CENTER); nav.setPadding(0,5,0,7); nav.setBackgroundColor(Color.WHITE);
        String[] tabs={"⌂\n发现","⌕\n搜索","▤\n歌单","◉\n我的"}; for(int i=0;i<tabs.length;i++){TextView t=label(tabs[i],12,i==0?ACCENT:MUTED,i==0); t.setGravity(Gravity.CENTER); nav.addView(t,new LinearLayout.LayoutParams(0,50,1)); t.setOnClickListener(v->openMusic());} root.addView(nav);
    }
    private LinearLayout row(){ LinearLayout l=new LinearLayout(this); l.setOrientation(LinearLayout.HORIZONTAL); return l; }
    private void openMusic() {
        if (webOpen) return; webOpen=true;
        root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL); root.setBackgroundColor(Color.WHITE); setContentView(root);
        LinearLayout bar=row(); bar.setPadding(16,8,16,8); bar.setGravity(Gravity.CENTER_VERTICAL); bar.setBackgroundColor(Color.WHITE);
        TextView back=label("‹",32,INK,false); back.setGravity(Gravity.CENTER); bar.addView(back,new LinearLayout.LayoutParams(44,44)); back.setOnClickListener(v->showHome());
        TextView title=label("在线搜索与播放",17,INK,true); title.setGravity(Gravity.CENTER); bar.addView(title,new LinearLayout.LayoutParams(0,44,1)); root.addView(bar);
        web=new WebView(this); web.setBackgroundColor(Color.WHITE); web.getSettings().setJavaScriptEnabled(true); web.getSettings().setDomStorageEnabled(true); web.setWebViewClient(new WebViewClient()); web.setWebChromeClient(new WebChromeClient()); root.addView(web,new LinearLayout.LayoutParams(-1,0,1));
        web.loadUrl("https://charlespikachu.github.io/musicsquare/");
    }
    @Override public void onBackPressed(){ if(webOpen){ if(web!=null && web.canGoBack()) web.goBack(); else showHome(); } else super.onBackPressed(); }
}
