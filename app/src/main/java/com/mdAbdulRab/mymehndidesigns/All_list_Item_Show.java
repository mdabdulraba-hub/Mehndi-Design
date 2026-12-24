package com.mdAbdulRab.mymehndidesigns;


import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class All_list_Item_Show extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ColorMehndiAdapter adapter;
    private List<Integer> imagesc = new ArrayList<>();
    private List<Integer> imagesb = new ArrayList<>();
    private List<Integer> imagesf = new ArrayList<>();
    private List<Integer> imagesfu = new ArrayList<>();
    private List<Integer> imagesl = new ArrayList<>();
    private List<Integer> imageso = new ArrayList<>();
    private List<Integer> imagesr = new ArrayList<>();
    private List<Integer> imagess = new ArrayList<>();
    private List<Integer> imagest = new ArrayList<>();
    private List<Integer> imagesw = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_all_list_item_show);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        getWindow().setStatusBarColor(ContextCompat.getColor(All_list_Item_Show.this, com.google.android.ads.nativetemplates.R.color.gnt_blue));

        //.................................................................................//
        //-----------------------------------------------------------------------------------------//
        // colorimage ----

        // Initialize Image Lists

        imagesc.add(R.drawable.a1);
        imagesc.add(R.drawable.a2);
        imagesc.add(R.drawable.c63);
        imagesc.add(R.drawable.a3);
        imagesc.add(R.drawable.a4);
        imagesc.add(R.drawable.a5);
        imagesc.add(R.drawable.c139);
        imagesc.add(R.drawable.a6);
        imagesc.add(R.drawable.a7);
        imagesc.add(R.drawable.a8);
        imagesc.add(R.drawable.a9);

        imagesc.add(R.drawable.a10);
        imagesc.add(R.drawable.a11);
        imagesc.add(R.drawable.a12);
        imagesc.add(R.drawable.a13);
        imagesc.add(R.drawable.a14);
        imagesc.add(R.drawable.a15);
        imagesc.add(R.drawable.as1);
        imagesc.add(R.drawable.as2);
        imagesc.add(R.drawable.as3);
        imagesc.add(R.drawable.c202);
        imagesc.add(R.drawable.c222);
        imagesc.add(R.drawable.as4);

        imagesc.add(R.drawable.c120);
        imagesc.add(R.drawable.c221);
        imagesc.add(R.drawable.c118);
        imagesc.add(R.drawable.as5);
        imagesc.add(R.drawable.as6);
        imagesc.add(R.drawable.as7);
        imagesc.add(R.drawable.as8);
        imagesc.add(R.drawable.as9);
        imagesc.add(R.drawable.c349);
        imagesc.add(R.drawable.c348);
        imagesc.add(R.drawable.as10);
        imagesc.add(R.drawable.as11);


        imagesc.add(R.drawable.as1);
        imagesc.add(R.drawable.c109);
        imagesc.add(R.drawable.c11);
        imagesc.add(R.drawable.c111);
        imagesc.add(R.drawable.c112);
        imagesc.add(R.drawable.c6);
        imagesc.add(R.drawable.c8);
        imagesc.add(R.drawable.c12);
        imagesc.add(R.drawable.c14);
        imagesc.add(R.drawable.c15);
        imagesc.add(R.drawable.c18);
        //  imagesc.add(R.drawable.c189);
        imagesc.add(R.drawable.c15);
        imagesc.add(R.drawable.c190);
        imagesc.add(R.drawable.c191);
        imagesc.add(R.drawable.c18);
        imagesc.add(R.drawable.c20);
        imagesc.add(R.drawable.c195);
        imagesc.add(R.drawable.c22);
        imagesc.add(R.drawable.c196);
        imagesc.add(R.drawable.c29);
        imagesc.add(R.drawable.c30);
        imagesc.add(R.drawable.c31);
        imagesc.add(R.drawable.c32);
        imagesc.add(R.drawable.c20);
        imagesc.add(R.drawable.c204);
        imagesc.add(R.drawable.c36);
        imagesc.add(R.drawable.c22);
        imagesc.add(R.drawable.c276);
        imagesc.add(R.drawable.c277);
        imagesc.add(R.drawable.c278);
        imagesc.add(R.drawable.c279);
        imagesc.add(R.drawable.c29);
        imagesc.add(R.drawable.c335);
        imagesc.add(R.drawable.c44);
        imagesc.add(R.drawable.c45);
        imagesc.add(R.drawable.c46);
        imagesc.add(R.drawable.c47);
        imagesc.add(R.drawable.c6);
        imagesc.add(R.drawable.a5);
        imagesc.add(R.drawable.c8);
        imagesc.add(R.drawable.c196);
        imagesc.add(R.drawable.a1);
        imagesc.add(R.drawable.c335);

        //------------------------------------------------------------------------------------------------------//
        //-------------------------------------------------------------------------------------------------------//
        //------- baby hand *

        imagesb.add(R.drawable.a143);
        imagesb.add(R.drawable.a144);
        imagesb.add(R.drawable.a145);
        imagesb.add(R.drawable.a146);
        imagesb.add(R.drawable.a147);
        imagesb.add(R.drawable.a81);
        imagesb.add(R.drawable.b72);
        imagesb.add(R.drawable.a82);
        imagesb.add(R.drawable.b78);
        imagesb.add(R.drawable.a83);
        imagesb.add(R.drawable.b78);





        imagesb.add(R.drawable.b1);
        imagesb.add(R.drawable.a84);
        imagesb.add(R.drawable.a85);
        imagesb.add(R.drawable.a86);
        imagesb.add(R.drawable.a87);
        imagesb.add(R.drawable.a88);
        imagesb.add(R.drawable.b14);
        imagesb.add(R.drawable.a89);
        imagesb.add(R.drawable.a90);
        imagesb.add(R.drawable.b16);
        imagesb.add(R.drawable.a91);
        imagesb.add(R.drawable.b18);
        imagesb.add(R.drawable.b2);
        //imagesb.add(R.drawable.b20);
        imagesb.add(R.drawable.b21);
        imagesb.add(R.drawable.b1);
        imagesb.add(R.drawable.b21);

        imagesb.add(R.drawable.b27);
        imagesb.add(R.drawable.b28);
        imagesb.add(R.drawable.b29);
        imagesb.add(R.drawable.b30);
        //imagesb.add(R.drawable.b40);

        //------------------------------------------------------------------------------------------------------//+
        //------------------------------------------------------------------------------------------------------//
        //--- finger

        imagesf.add(R.drawable.a133);
        imagesf.add(R.drawable.a134);
        imagesf.add(R.drawable.a135);
        imagesf.add(R.drawable.a136);
        imagesf.add(R.drawable.a137);
        imagesf.add(R.drawable.a138);
        imagesf.add(R.drawable.a139);
        imagesf.add(R.drawable.a140);
        imagesf.add(R.drawable.a142);
        imagesf.add(R.drawable.a141);


        imagesf.add(R.drawable.f1);
        imagesf.add(R.drawable.f10);
        imagesf.add(R.drawable.f11);
        imagesf.add(R.drawable.f5);
        imagesf.add(R.drawable.f7);
        imagesf.add(R.drawable.f15);
        imagesf.add(R.drawable.f10);
        imagesf.add(R.drawable.f3);
        imagesf.add(R.drawable.f30);
        imagesf.add(R.drawable.f31);
        imagesf.add(R.drawable.f33);
        imagesf.add(R.drawable.f34);
        imagesf.add(R.drawable.f5);
        imagesf.add(R.drawable.f36);

        imagesf.add(R.drawable.f4);
        imagesf.add(R.drawable.f56);
        imagesf.add(R.drawable.f58);
        imagesf.add(R.drawable.f33);
        imagesf.add(R.drawable.f7);
        imagesf.add(R.drawable.f36);
        imagesf.add(R.drawable.f1);

        //------------------------------------------------------------------------------------------------------------//
        //....................................................................................................//
        //------------- full

        imagesfu.add(R.drawable.a148);
        imagesfu.add(R.drawable.fo1);
        imagesfu.add(R.drawable.fo10);
        imagesfu.add(R.drawable.fo3);
        imagesfu.add(R.drawable.a92);
        imagesfu.add(R.drawable.a93);
        imagesfu.add(R.drawable.a94);
        imagesfu.add(R.drawable.a95);
        imagesfu.add(R.drawable.a96);
        imagesfu.add(R.drawable.a97);
        imagesfu.add(R.drawable.fo10);
        imagesfu.add(R.drawable.fo17);

        imagesfu.add(R.drawable.a98);
        imagesfu.add(R.drawable.a99);
        imagesfu.add(R.drawable.a100);
        imagesfu.add(R.drawable.a101);
        imagesfu.add(R.drawable.a102);
        imagesfu.add(R.drawable.fo3);
        imagesfu.add(R.drawable.a93);
        imagesfu.add(R.drawable.fo4);
        imagesfu.add(R.drawable.fo3);
        imagesfu.add(R.drawable.fo1);
        imagesfu.add(R.drawable.fo10);
        imagesfu.add(R.drawable.fo3);
        imagesfu.add(R.drawable.fo4);

        //----------------------------------------------------------------------------------------------------------//
        //----------------------------------------------------------------------------------------------------//
        //------ lag *


        imagesl.add(R.drawable.a100);
        imagesl.add(R.drawable.a101);
        imagesl.add(R.drawable.a102);
        imagesl.add(R.drawable.a103);
        imagesl.add(R.drawable.a104);
        imagesl.add(R.drawable.a105);
        imagesl.add(R.drawable.a106);
        imagesl.add(R.drawable.a107);
        imagesl.add(R.drawable.a108);
        imagesl.add(R.drawable.a109);
        imagesl.add(R.drawable.a110);
        imagesl.add(R.drawable.a111);
        imagesl.add(R.drawable.a149);
        imagesl.add(R.drawable.a145);

        imagesl.add(R.drawable.l3);
        imagesl.add(R.drawable.a61);
        imagesl.add(R.drawable.a62);
        imagesl.add(R.drawable.a63);
        imagesl.add(R.drawable.a64);
        imagesl.add(R.drawable.l139);
        imagesl.add(R.drawable.a65);
        imagesl.add(R.drawable.a66);
        imagesl.add(R.drawable.a67);
        imagesl.add(R.drawable.a68);
        imagesl.add(R.drawable.a69);
        imagesl.add(R.drawable.a70);
        imagesl.add(R.drawable.a71);
        imagesl.add(R.drawable.a72);
        imagesl.add(R.drawable.l166);
        imagesl.add(R.drawable.l137);


        imagesl.add(R.drawable.l1);
        //  imagesl.add(R.drawable.l2);
        //  imagesl.add(R.drawable.l10);
        imagesl.add(R.drawable.a73);
        imagesl.add(R.drawable.a74);
        imagesl.add(R.drawable.a75);
        // imagesl.add(R.drawable.l7);
        imagesl.add(R.drawable.a76);
        imagesl.add(R.drawable.a77);
        //  imagesl.add(R.drawable.l10);
        imagesl.add(R.drawable.a78);
        imagesl.add(R.drawable.a79);
        imagesl.add(R.drawable.l187);
        imagesl.add(R.drawable.l19);
        imagesl.add(R.drawable.l1);
        imagesl.add(R.drawable.l23);
        imagesl.add(R.drawable.a80);
        imagesl.add(R.drawable.l25);
        imagesl.add(R.drawable.l19);
        imagesl.add(R.drawable.l26);
        // imagesl.add(R.drawable.l27);
        //  imagesl.add(R.drawable.l28);
        imagesl.add(R.drawable.l23);
        imagesl.add(R.drawable.as12);
        imagesl.add(R.drawable.l25);
        imagesl.add(R.drawable.as13);


        imagesl.add(R.drawable.l1);
        imagesl.add(R.drawable.l36);
        imagesl.add(R.drawable.as14);
        imagesl.add(R.drawable.as15);
        imagesl.add(R.drawable.as16);
        imagesl.add(R.drawable.as17);
        imagesl.add(R.drawable.as22);
        imagesl.add(R.drawable.l55);
        imagesl.add(R.drawable.as21);
        imagesl.add(R.drawable.as18);
        imagesl.add(R.drawable.as20);
        imagesl.add(R.drawable.as19);
        imagesl.add(R.drawable.as23);
        imagesl.add(R.drawable.as24);

        //----------------------------------------------------------------------------------------------------------//
        //------------------------------------------------------------------------------------------------------------//
        //......>   one hand

        imageso.add(R.drawable.a119);
        imageso.add(R.drawable.a120);
        imageso.add(R.drawable.a121);
        imageso.add(R.drawable.a122);
        imageso.add(R.drawable.a123);
        imageso.add(R.drawable.a124);
        imageso.add(R.drawable.a125);

        imageso.add(R.drawable.a16);
        imageso.add(R.drawable.a17);
        imageso.add(R.drawable.ohand360);
        imageso.add(R.drawable.a18);
        imageso.add(R.drawable.a19);
        imageso.add(R.drawable.a20);
        imageso.add(R.drawable.a21);
        imageso.add(R.drawable.a22);
        imageso.add(R.drawable.a23);
        imageso.add(R.drawable.ohand131);
        imageso.add(R.drawable.ohand113);
        imageso.add(R.drawable.a24);
        imageso.add(R.drawable.ohand367);
        imageso.add(R.drawable.a25);
        imageso.add(R.drawable.a26);
        imageso.add(R.drawable.ohand345);
        imageso.add(R.drawable.a27);
        imageso.add(R.drawable.a28);
        imageso.add(R.drawable.a29);
        imageso.add(R.drawable.a30);



        imageso.add(R.drawable.ohand1);
        imageso.add(R.drawable.ohand119);
        imageso.add(R.drawable.ohand137);
        imageso.add(R.drawable.ohand152);
        imageso.add(R.drawable.ohand153);
        imageso.add(R.drawable.ohand163);
        imageso.add(R.drawable.ohand152);
        imageso.add(R.drawable.ohand1);
        imageso.add(R.drawable.ohand163);
        imageso.add(R.drawable.ohand119);


        //-----------------------------------------------------------------------------------------------------//+
        //--------------------------------------------------------------------------------------------------------//
        //--------->  ramaden  --->


        imagesr.add(R.drawable.ohand182);
        imagesr.add(R.drawable.ohand238);

        imagesr.add(R.drawable.ra1);
        imagesr.add(R.drawable.ra2);
        imagesr.add(R.drawable.ra3);
        imagesr.add(R.drawable.ra4);
        imagesr.add(R.drawable.ra5);
        imagesr.add(R.drawable.ra6);
        imagesr.add(R.drawable.ra7);
        imagesr.add(R.drawable.ra8);
        imagesr.add(R.drawable.ra9);
        imagesr.add(R.drawable.ra10);
        imagesr.add(R.drawable.ra11);
        imagesr.add(R.drawable.ra12);

        imagesr.add(R.drawable.ra13);
        imagesr.add(R.drawable.ra14);
        imagesr.add(R.drawable.ra15);
        imagesr.add(R.drawable.ra16);
        imagesr.add(R.drawable.ra17);
        imagesr.add(R.drawable.ra18);
        imagesr.add(R.drawable.ra19);
        imagesr.add(R.drawable.ra20);
        imagesr.add(R.drawable.ra21);
        imagesr.add(R.drawable.ra22);
        imagesr.add(R.drawable.ra23);
        imagesr.add(R.drawable.ra24);

        imagesr.add(R.drawable.ra25);
        imagesr.add(R.drawable.ra26);
        imagesr.add(R.drawable.ra27);
        imagesr.add(R.drawable.ra28);
        imagesr.add(R.drawable.ra29);
        imagesr.add(R.drawable.ra30);
        imagesr.add(R.drawable.ra31);
        imagesr.add(R.drawable.ra32);
        imagesr.add(R.drawable.ra33);
        imagesr.add(R.drawable.ra34);
        imagesr.add(R.drawable.ra35);
        imagesr.add(R.drawable.ra36);

        imagesr.add(R.drawable.ra37);
        imagesr.add(R.drawable.ra38);
        imagesr.add(R.drawable.ra39);
        imagesr.add(R.drawable.ra40);
        imagesr.add(R.drawable.ra41);
        imagesr.add(R.drawable.ra43);
        imagesr.add(R.drawable.ra44);
        imagesr.add(R.drawable.ra45);
        imagesr.add(R.drawable.ra46);
        imagesr.add(R.drawable.ra47);
        imagesr.add(R.drawable.ra48);
        imagesr.add(R.drawable.ra49);

        imagesr.add(R.drawable.ra50);
        imagesr.add(R.drawable.ra51);
        imagesr.add(R.drawable.ra52);
        imagesr.add(R.drawable.ra53);
        imagesr.add(R.drawable.ra55);

        imagesr.add(R.drawable.r1);
        imagesr.add(R.drawable.r2);
        imagesr.add(R.drawable.r3);
        imagesr.add(R.drawable.r4);
        imagesr.add(R.drawable.r5);
        imagesr.add(R.drawable.r6);
        imagesr.add(R.drawable.r7);
        imagesr.add(R.drawable.r8);
        imagesr.add(R.drawable.r9);
        imagesr.add(R.drawable.r10);
        imagesr.add(R.drawable.r11);
        imagesr.add(R.drawable.r12);

        imagesr.add(R.drawable.r13);

        //------------------------------------------------------------------------------------------//
        //------------------------------------------------------------------------------------------------//
        //---------------->  sampul >

        imagess.add(R.drawable.a126);
        imagess.add(R.drawable.a127);
        imagess.add(R.drawable.a128);
        imagess.add(R.drawable.a129);
        imagess.add(R.drawable.a130);
        imagess.add(R.drawable.a131);
        imagess.add(R.drawable.a132);

        imagess.add(R.drawable.a46);
        imagess.add(R.drawable.a47);
        imagess.add(R.drawable.s128);
        imagess.add(R.drawable.s159);
        imagess.add(R.drawable.a48);
        imagess.add(R.drawable.a49);
        imagess.add(R.drawable.a49);
        imagess.add(R.drawable.a50);
        imagess.add(R.drawable.s15);
        imagess.add(R.drawable.a51);
        imagess.add(R.drawable.a52);
        imagess.add(R.drawable.a53);
        imagess.add(R.drawable.a54);

        imagess.add(R.drawable.a55);
        imagess.add(R.drawable.a56);
        imagess.add(R.drawable.a57);
        imagess.add(R.drawable.a58);
        imagess.add(R.drawable.a59);
        imagess.add(R.drawable.a60);
        imagess.add(R.drawable.s137);
        imagess.add(R.drawable.s17);
        imagess.add(R.drawable.s18);
        imagess.add(R.drawable.s186);
        imagess.add(R.drawable.s19);

        imagess.add(R.drawable.s17);
        imagess.add(R.drawable.s211);
        imagess.add(R.drawable.s19);
        imagess.add(R.drawable.s20);
        imagess.add(R.drawable.s21);
        imagess.add(R.drawable.s22);
        imagess.add(R.drawable.s23);
        imagess.add(R.drawable.s236);
        imagess.add(R.drawable.s273);
        imagess.add(R.drawable.s69);
        imagess.add(R.drawable.s21);
        imagess.add(R.drawable.s20);


        //--------------------------------------------------------------------------------------------------------------//
        //-------------------------------------------------------------------------------------------------//
        //--------> tow >

        imagest.add(R.drawable.a112);
        imagest.add(R.drawable.a113);
        imagest.add(R.drawable.a114);
        imagest.add(R.drawable.a115);
        imagest.add(R.drawable.a116);
        imagest.add(R.drawable.a117);
        imagest.add(R.drawable.a118);


        imagest.add(R.drawable.a31);
        imagest.add(R.drawable.a32);
        imagest.add(R.drawable.a33);
        imagest.add(R.drawable.a34);
        imagest.add(R.drawable.a35);
        imagest.add(R.drawable.a36);
        imagest.add(R.drawable.a37);
        imagest.add(R.drawable.th82);
        imagest.add(R.drawable.th219);
        imagest.add(R.drawable.th135);
        imagest.add(R.drawable.th216);

        imagest.add(R.drawable.th92);
        imagest.add(R.drawable.a38);
        imagest.add(R.drawable.th196);

        imagest.add(R.drawable.a39);
        imagest.add(R.drawable.th170);
        imagest.add(R.drawable.th130);
        imagest.add(R.drawable.a39);
        imagest.add(R.drawable.a40);
        imagest.add(R.drawable.th123);
        imagest.add(R.drawable.a41);

        imagest.add(R.drawable.th1);
        imagest.add(R.drawable.a42);
        imagest.add(R.drawable.a43);
        imagest.add(R.drawable.th10);
        imagest.add(R.drawable.th11);
        imagest.add(R.drawable.th12);
        imagest.add(R.drawable.th15);
        imagest.add(R.drawable.a44);
        imagest.add(R.drawable.th9);
        imagest.add(R.drawable.th155);
        imagest.add(R.drawable.th11);
        imagest.add(R.drawable.th156);

        imagest.add(R.drawable.a45);
        imagest.add(R.drawable.a32);
        imagest.add(R.drawable.th15);
        imagest.add(R.drawable.th163);
        imagest.add(R.drawable.th164);
        imagest.add(R.drawable.th166);
        imagest.add(R.drawable.th10);
        imagest.add(R.drawable.a30);
        imagest.add(R.drawable.th206);
        imagest.add(R.drawable.th209);



        imagest.add(R.drawable.th225);
        imagest.add(R.drawable.th34);
        imagest.add(R.drawable.th37);
        imagest.add(R.drawable.th74);
        imagest.add(R.drawable.th39);
        imagest.add(R.drawable.th1);
        imagest.add(R.drawable.th80);
        imagest.add(R.drawable.th9);

        //-------------------------------------------------------------------------------------------------------//
        //-----------------------------------------------------------------------------------------------------------------//
        //---------------> word >>

        imagesw.add(R.drawable.w1);
        imagesw.add(R.drawable.wa3);
        imagesw.add(R.drawable.wa5);
        imagesw.add(R.drawable.wa6);
        imagesw.add(R.drawable.wa9);
        imagesw.add(R.drawable.wa14);
        imagesw.add(R.drawable.wa15);
        imagesw.add(R.drawable.wa16);


        imagesw.add(R.drawable.wa21);
        imagesw.add(R.drawable.wa24);
        imagesw.add(R.drawable.wa34);
        imagesw.add(R.drawable.wa35);
        imagesw.add(R.drawable.wa36);
        imagesw.add(R.drawable.wa37);
        imagesw.add(R.drawable.wa38);
        imagesw.add(R.drawable.wa39);
        imagesw.add(R.drawable.wa40);

        imagesw.add(R.drawable.wa41);
        imagesw.add(R.drawable.wa42);
        imagesw.add(R.drawable.wa43);
        imagesw.add(R.drawable.wa44);
        imagesw.add(R.drawable.wa45);
        imagesw.add(R.drawable.wa46);
        imagesw.add(R.drawable.wa47);
        imagesw.add(R.drawable.wa48);
        imagesw.add(R.drawable.wa49);
        imagesw.add(R.drawable.wa50);

        imagesw.add(R.drawable.wa51);
        imagesw.add(R.drawable.wa52);
        imagesw.add(R.drawable.wa54);
        imagesw.add(R.drawable.wa56);
        imagesw.add(R.drawable.wa59);
        imagesw.add(R.drawable.wa60);

        imagesw.add(R.drawable.wa61);
        imagesw.add(R.drawable.wa62);
        imagesw.add(R.drawable.wa69);
        imagesw.add(R.drawable.wa70);
        imagesw.add(R.drawable.wa71);




        imagesw.add(R.drawable.w31);
        imagesw.add(R.drawable.w4);
        imagesw.add(R.drawable.w7);
        imagesw.add(R.drawable.w14);
        imagesw.add(R.drawable.w15);
        imagesw.add(R.drawable.w44);
        imagesw.add(R.drawable.w45);




        // Get Intent Data Safely
        String listType = getIntent().getStringExtra("listType");
        if (listType == null) listType = ""; // Avoid NullPointerException

        // Set adapter based on received data
        if ("ItemColor".equals(listType)) {
            adapter = new ColorMehndiAdapter(this, imagesc);
        } else if ("ItemOne".equals(listType)){
            adapter = new ColorMehndiAdapter(this, imageso);
        } else if ("Itemtwo".equals(listType)){
            adapter = new ColorMehndiAdapter(this, imagest);
        } else if ("ItemFunger".equals(listType)){
            adapter = new ColorMehndiAdapter(this, imagesf);
        } else if ("ItemLay".equals(listType)){
            adapter = new ColorMehndiAdapter(this, imagesl);
        } else if ("ItemFull".equals(listType)){
            adapter = new ColorMehndiAdapter(this, imagesfu);
        }else if ("ItemBaby".equals(listType)){
            adapter = new ColorMehndiAdapter(this, imagesb);
        } else if ("ItemRamaden".equals(listType)){
            adapter = new ColorMehndiAdapter(this, imagesr);
        } else if ("ItemSumple".equals(listType)){
            adapter = new ColorMehndiAdapter(this, imagess);
        } else if ("ItemWord".equals(listType)){
            adapter = new ColorMehndiAdapter(this, imagesw);
        }

        recyclerView.setAdapter(adapter);
    }
}
