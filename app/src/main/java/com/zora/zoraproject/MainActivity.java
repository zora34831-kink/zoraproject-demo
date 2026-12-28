package com.zora.zoraproject;

import android.app.*;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.*;
import android.widget.*;
import java.util.*;

public class MainActivity extends Activity {
    final int INK=Color.rgb(25,25,25), PAPER=Color.WHITE, YELLOW=Color.rgb(255,153,72), BLUE=Color.rgb(173,211,255), GREEN=Color.rgb(174,224,177), WHITE=Color.WHITE, MUTED=Color.rgb(105,105,105);
    LinearLayout root,body,navBar,loginCard;
    String user="";
    int balance=125000;
    ArrayList<String> orders=new ArrayList<>();
    String[][] items={{"Pulsa Telkomsel 10K","Pulsa","12.500","phone"},{"Paket Data 5GB","Data","24.000","signal"},{"Token PLN 20K","PLN","21.500","bolt"},{"Voucher Game 86 DM","Game","20.000","game"},{"E-Wallet 25K","E-Wallet","26.000","wallet"}};

    @Override public void onCreate(Bundle b){
        super.onCreate(b);
        getWindow().setStatusBarColor(PAPER);
        getWindow().setNavigationBarColor(PAPER);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        if (android.os.Build.VERSION.SDK_INT >= 30) getWindow().setDecorFitsSystemWindows(true);\n        auth();
    }
    class IconView extends View {
        final String kind; final Paint p=new Paint(3);
        IconView(String k){super(MainActivity.this);kind=k;}
        @Override protected void onDraw(Canvas c){super.onDraw(c);float u=Math.min(getWidth(),getHeight()),x=getWidth()/2f,y=getHeight()/2f;p.setColor(INK);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(Math.max(2,u*.075f));p.setStrokeCap(Paint.Cap.ROUND);p.setStrokeJoin(Paint.Join.ROUND);
            if(kind.equals("phone")){c.drawRoundRect(x-u*.22f,y-u*.34f,x+u*.22f,y+u*.34f,u*.07f,u*.07f,p);c.drawLine(x-u*.09f,y+u*.23f,x+u*.09f,y+u*.23f,p);}
            else if(kind.equals("signal")){c.drawArc(x-u*.34f,y-u*.2f,x+u*.34f,y+u*.48f,205,130,false,p);c.drawArc(x-u*.2f,y-u*.05f,x+u*.2f,y+u*.35f,205,130,false,p);p.setStyle(Paint.Style.FILL);c.drawCircle(x,y+u*.22f,u*.04f,p);}
            else if(kind.equals("bolt")){android.graphics.Path a=new android.graphics.Path();a.moveTo(x+u*.08f,y-u*.36f);a.lineTo(x-u*.2f,y+u*.03f);a.lineTo(x-u*.01f,y+u*.03f);a.lineTo(x-u*.08f,y+u*.36f);a.lineTo(x+u*.22f,y-u*.08f);a.lineTo(x+u*.03f,y-u*.08f);a.close();p.setStyle(Paint.Style.FILL);c.drawPath(a,p);}
            else if(kind.equals("game")){c.drawRoundRect(x-u*.35f,y-u*.22f,x+u*.35f,y+u*.22f,u*.1f,u*.1f,p);c.drawLine(x-u*.2f,y,x-u*.05f,y,p);c.drawLine(x-u*.125f,y-u*.075f,x-u*.125f,y+u*.075f,p);p.setStyle(Paint.Style.FILL);c.drawCircle(x+u*.16f,y-u*.04f,u*.03f,p);c.drawCircle(x+u*.23f,y+u*.06f,u*.03f,p);}
            else if(kind.equals("wallet")){c.drawRoundRect(x-u*.32f,y-u*.22f,x+u*.32f,y+u*.25f,u*.06f,u*.06f,p);c.drawRoundRect(x+u*.02f,y-u*.08f,x+u*.34f,y+u*.12f,u*.04f,u*.04f,p);}
            else if(kind.equals("home")){android.graphics.Path a=new android.graphics.Path();a.moveTo(x-u*.34f,y);a.lineTo(x,y-u*.3f);a.lineTo(x+u*.34f,y);a.moveTo(x-u*.25f,y-u*.04f);a.lineTo(x-u*.25f,y+u*.3f);a.lineTo(x+u*.25f,y+u*.3f);a.lineTo(x+u*.25f,y-u*.04f);c.drawPath(a,p);}
            else if(kind.equals("grid")){for(int a=-1;a<=1;a++)for(int b=-1;b<=1;b++)c.drawRect(x+a*u*.19f-u*.065f,y+b*u*.19f-u*.065f,x+a*u*.19f+u*.065f,y+b*u*.19f+u*.065f,p);}
            else if(kind.equals("list")){for(int a=-1;a<=1;a++)c.drawLine(x-u*.28f,y+a*u*.19f,x+u*.28f,y+a*u*.19f,p);}
            else if(kind.equals("user")){c.drawCircle(x,y-u*.14f,u*.13f,p);c.drawArc(x-u*.3f,y+u*.02f,x+u*.3f,y+u*.45f,180,180,false,p);}
        }
    }
    GradientDrawable bg(int color,int radius,int stroke){
        GradientDrawable d=new GradientDrawable(); d.setColor(color); d.setCornerRadius(radius); d.setStroke(stroke,INK); return d;
    }
    TextView text(String s,int size){
        TextView t=new TextView(this); t.setText(s); t.setTextColor(INK); t.setTextSize(size); t.setTypeface(Typeface.create("sans-serif",Typeface.BOLD)); return t;
    }
    TextView small(String s){TextView t=text(s,11);t.setTextColor(MUTED);return t;}
    LinearLayout vertical(){LinearLayout l=new LinearLayout(this);l.setOrientation(1);return l;}
    LinearLayout horizontal(){LinearLayout l=new LinearLayout(this);l.setOrientation(0);l.setGravity(Gravity.CENTER_VERTICAL);return l;}
    void page(String title){
        root=vertical(); root.setPadding(15,10,15,7); root.setBackgroundColor(PAPER); setContentView(root);
        root.setOnApplyWindowInsetsListener((v,insets)->{
            int topInset=insets.getSystemWindowInsetTop();
            int bottomInset=insets.getSystemWindowInsetBottom();
            v.setPadding(15,Math.max(18,topInset+8),15,Math.max(8,bottomInset+5));
            return insets;
        });
        root.requestApplyInsets();
        LinearLayout top=horizontal(); TextView brand=text("ZORA.",19); top.addView(brand,new LinearLayout.LayoutParams(0,-2,1)); TextView tag=small("DEMO STORE  /  v1.0");top.addView(tag);root.addView(top);
        View line=new View(this);line.setBackgroundColor(INK);LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,3);lp.topMargin=7;lp.bottomMargin=9;root.addView(line,lp);
        ScrollView scroll=new ScrollView(this);scroll.setFillViewport(false);body=vertical();scroll.addView(body);root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));
        TextView heading=text(title,20);LinearLayout.LayoutParams hp=new LinearLayout.LayoutParams(-1,-2);hp.bottomMargin=5;body.addView(heading,hp);
    }
    void gap(int h){View v=new View(this);body.addView(v,new LinearLayout.LayoutParams(1,h));}
    void panel(View v,int color){
        v.setPadding(12,10,12,10);v.setBackground(bg(color,5,3));
        LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.setMargins(0,5,3,5);body.addView(v,p);
    }
    TextView action(String s,Runnable r){
        TextView b=text(s,13);b.setGravity(Gravity.CENTER);b.setPadding(12,10,12,10);b.setBackground(bg(YELLOW,4,3));b.setOnClickListener(v->r.run());return b;
    }
    EditText field(String hint,int type){
        EditText e=new EditText(this);e.setSingleLine(true);e.setTextSize(14);e.setTextColor(INK);e.setHint(hint);e.setInputType(type);e.setPadding(12,8,12,8);e.setBackground(bg(WHITE,4,2));return e;
    }
    void auth(){
        page("MASUK KE TOKO");
        TextView hero=text("TOKO DIGITAL,\\nLEBIH PRAKTIS.",29);
        hero.setLineSpacing(0,1.0f);
        body.addView(hero);
        TextView intro=small("PULSA  •  DATA  •  PLN  •  VOUCHER GAME");
        LinearLayout.LayoutParams introP=new LinearLayout.LayoutParams(-1,-2);
        introP.topMargin=3;
        body.addView(intro,introP);
        gap(12);
        loginCard=vertical();
        loginCard.setPadding(12,12,12,12);
        loginCard.setBackground(bg(BLUE,5,3));
        TextView loginTitle=text("MASUK / DAFTAR",16);
        loginCard.addView(loginTitle);
        loginCard.addView(small("AKUN DEMO • DATA TERSIMPAN LOKAL"));
        EditText name=field("Username",1),pass=field("Password",129);
        LinearLayout.LayoutParams fp=new LinearLayout.LayoutParams(-1,-2);
        fp.topMargin=8;
        loginCard.addView(name,fp);
        LinearLayout.LayoutParams fp2=new LinearLayout.LayoutParams(-1,-2);
        fp2.topMargin=7;
        loginCard.addView(pass,fp2);
        TextView go=action("MASUK / DAFTAR",()->{
            if(name.getText().toString().trim().isEmpty()){name.setError("Isi username");return;}
            if(pass.length()<4){pass.setError("Minimal 4 karakter");return;}
            user=name.getText().toString().trim();
            home();
        });
        LinearLayout.LayoutParams gp=new LinearLayout.LayoutParams(-1,-2);
        gp.topMargin=10;
        loginCard.addView(go,gp);
        body.addView(loginCard,new LinearLayout.LayoutParams(-1,-2));
        gap(8);
        TextView disclaimer=small("MODE SIMULASI • TANPA PEMBAYARAN NYATA");
        disclaimer.setGravity(Gravity.CENTER);
        body.addView(disclaimer);
    }
    void home(){
        page("BERANDA");
        LinearLayout wallet=vertical();
        wallet.addView(small("TOTAL SALDO DEMO"));
        wallet.addView(text("Rp "+String.format("%,d",balance).replace(',','.'),28));
        TextView note=small("SALDO SIMULASI • AMAN UNTUK DEMO");
        wallet.addView(note);
        TextView dep=action("+ TOP UP",()->deposit());
        LinearLayout.LayoutParams dp=new LinearLayout.LayoutParams(-2,-2);dp.topMargin=8;wallet.addView(dep,dp);
        panel(wallet,GREEN);
        section("AKSES CEPAT");
        LinearLayout quick=horizontal();
        addQuick(quick,"＋","TOP UP",()->deposit(),GREEN);
        addQuick(quick,"▦","BELI",()->categories(),BLUE);
        addQuick(quick,"➤","KIRIM",()->new AlertDialog.Builder(this).setTitle("Kirim").setMessage("Fitur kirim tersedia sebagai simulasi demo.").setPositiveButton("OK",null).show(),YELLOW);
        addQuick(quick,"↻","RIWAYAT",()->history(),WHITE);
        body.addView(quick);
        TextView ticker=text("ZORA PROJECT  /  PRODUK DIGITAL  /  MODE DEMO",10);
        ticker.setTextColor(WHITE);ticker.setPadding(8,8,8,8);ticker.setBackground(bg(INK,3,2));
        LinearLayout.LayoutParams tp=new LinearLayout.LayoutParams(-1,-2);tp.topMargin=10;body.addView(ticker,tp);
        section("PILIH KATEGORI");
        LinearLayout grid=vertical();
        for(int i=0;i<items.length;i+=2){
            LinearLayout row=horizontal();
            addCategory(row,items[i][3],items[i][1]);
            if(i+1<items.length)addCategory(row,items[i+1][3],items[i+1][1]);
            grid.addView(row);
        }
        body.addView(grid);
        section("PRODUK PILIHAN");
        for(int i=0;i<items.length;i++)product(i);
        navigation("home");
    }
    void addQuick(LinearLayout row,String glyph,String caption,Runnable run,int color){
        LinearLayout tile=vertical();tile.setGravity(Gravity.CENTER);tile.setPadding(3,7,3,7);tile.setBackground(bg(color,4,3));
        tile.addView(new IconView(glyph),new LinearLayout.LayoutParams(27,27));
        TextView label=text(caption,9);label.setGravity(Gravity.CENTER);LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.topMargin=3;tile.addView(label,lp);
        LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,-2,1);p.setMargins(2,2,4,2);row.addView(tile,p);tile.setOnClickListener(v->run.run());
    }
    void addCategory(LinearLayout row,String glyph,String name){
        LinearLayout tile=vertical();tile.setGravity(Gravity.CENTER);tile.setPadding(5,8,5,8);tile.setBackground(bg(WHITE,4,2));
        tile.addView(new IconView(glyph),new LinearLayout.LayoutParams(27,27));
        TextView caption=text(name,11);caption.setGravity(Gravity.CENTER);LinearLayout.LayoutParams cp=new LinearLayout.LayoutParams(-1,-2);cp.topMargin=4;tile.addView(caption,cp);
        LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,-2,1);p.setMargins(2,3,4,3);row.addView(tile,p);tile.setOnClickListener(v->category(name));
    }
    void section(String s){TextView t=text(s,15);LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.topMargin=12;p.bottomMargin=2;body.addView(t,p);}
    void product(int i){
        int[] colors={GREEN,BLUE,YELLOW,Color.rgb(255,178,201),GREEN};
        LinearLayout c=horizontal();c.setPadding(12,10,12,10);
        IconView icon=new IconView(items[i][3]);icon.setBackground(bg(WHITE,4,2));
        LinearLayout.LayoutParams ip=new LinearLayout.LayoutParams(42,42);ip.rightMargin=10;c.addView(icon,ip);
        LinearLayout info=vertical();info.addView(text(items[i][0],14));info.addView(small(items[i][1]+"  •  Rp "+items[i][2]));
        c.addView(info,new LinearLayout.LayoutParams(0,-2,1));TextView open=action("BUKA",()->detail(i));c.addView(open);
        panel(c,colors[i%colors.length]);
    }
    void category(String cat){
        page(cat.toUpperCase());for(int i=0;i<items.length;i++)if(items[i][1].equals(cat))product(i);navigation("category");
    }
    void detail(int i){
        page("DETAIL PRODUK");IconView icon=new IconView(items[i][3]);body.addView(icon,new LinearLayout.LayoutParams(54,54));body.addView(text(items[i][0],22));gap(4);
        panel(small("HARGA DEMO"),BLUE);panel(text("Rp "+items[i][2],25),WHITE);
        panel(action("BUAT PESANAN DEMO  →",()->new AlertDialog.Builder(this).setTitle("Konfirmasi pesanan").setMessage("Ini hanya simulasi. Tidak ada pembayaran sungguhan.").setNegativeButton("BATAL",null).setPositiveButton("LANJUT", (d,w)->{orders.add(items[i][0]+" • Rp "+items[i][2]);new AlertDialog.Builder(this).setTitle("Berhasil").setMessage("Pesanan demo berhasil dibuat.").setPositiveButton("OK",(a,b)->home()).show();}).show()),YELLOW);
        navigation("detail");
    }
    void deposit(){
        page("ISI SALDO DEMO");EditText amount=field("Nominal (contoh 50000)",2);panel(amount,WHITE);
        panel(action("TAMBAH SALDO SIMULASI",()->{try{int n=Integer.parseInt(amount.getText().toString());if(n<1000||n>10000000)throw new Exception();balance+=n;home();}catch(Exception e){amount.setError("Masukkan 1.000 sampai 10.000.000");}}),YELLOW);
    }
    void history(){
        page("PESANAN SAYA");
        if(orders.isEmpty())panel(text("BELUM ADA PESANAN.",14),WHITE);
        for(String s:orders){LinearLayout c=vertical();c.addView(text(s,14));c.addView(small("STATUS • SIMULASI"));panel(c,WHITE);}
        navigation("history");
    }
    void profile(){
        page("PROFIL");panel(text(user,21),BLUE);panel(small("ZORAPROJECT  •  DEMO v1.0.0"),WHITE);
        panel(action("KELUAR AKUN",()->{user="";auth();}),YELLOW);navigation("profile");
    }
    void navigation(String active){
        navBar=horizontal();navBar.setPadding(3,5,3,2);navBar.setBackground(bg(WHITE,5,3));
        String[][] tabs={{"home","HOME","home"},{"grid","KATEGORI","category"},{"list","PESANAN","history"},{"user","PROFIL","profile"}};
        for(String[] tab:tabs){
            LinearLayout item=vertical();item.setGravity(Gravity.CENTER);item.setPadding(2,4,2,3);
            IconView glyph=new IconView(tab[0]);TextView name=text(tab[1],8);name.setGravity(Gravity.CENTER);
            if(active.equals(tab[2])){glyph.setTextColor(Color.rgb(180,125,0));name.setTextColor(INK);}
            item.addView(glyph,new LinearLayout.LayoutParams(22,22));item.addView(name);
            item.setOnClickListener(v->{switch(tab[2]){case "home":home();break;case "category":categories();break;case "history":history();break;case "profile":profile();break;}});
            navBar.addView(item,new LinearLayout.LayoutParams(0,-2,1));
        }
        root.addView(navBar);
    }
    void categories(){
        page("SEMUA KATEGORI");
        for(String[] it:items){final String c=it[1];LinearLayout row=horizontal();row.addView(new IconView(it[3]),new LinearLayout.LayoutParams(30,30));row.addView(text("   "+c,15),new LinearLayout.LayoutParams(0,-2,1));row.addView(action("BUKA",()->category(c)));panel(row,WHITE);}
        navigation("category");
    }
}