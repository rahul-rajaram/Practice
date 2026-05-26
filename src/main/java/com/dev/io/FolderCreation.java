package com.dev.io;

import java.io.File;

public class FolderCreation {

    public static void main(String[] args) {
        String [] Folders = {"24CS0010 - A VISHAL",
                "24CS0036 - AKASH A L",
                "24CS0065 - ANISHA D",
                "24CS0068 - Anulekaa Sivanesan",
                "24CS0090 - ASHFAQ AHAMED A",
                "24CS0101 - Athishaya k",
                "24CS0128 - Bavathaarani R",
                "24CS0139 - Bhimareddy Snehal",
                "24CS0191 - Dhanushiya P",
                "24CS0206 - Dharshini Tamizhmaran",
                "24CS0210 - DHARUN KRISHNA T",
                "24CS0247 - G R NITESHRAJ",
                "24CS0257 - George Kingsley Renee Matthew",
                "24CS0263 - GOKULA KRISHNAN S",
                "24CS0271 - Gowthaman M",
                "24CS0286 - Hari Venkatanarayanan V",
                "24CS0293 - HARINE R",
                "24CS0304 - Harish Madhavan S",
                "24CS0308 - HARISHWAR K",
                "24CS0338 - J KOUSHALYASHREE",
                "24CS0350 - Jaishree M S",
                "24CS0366 - Jayasri K",
                "24CS0410 - Karthi G A",
                "24CS0411 - Karthick Raghul S J",
                "24CS0420 - Kavibhagya K",
                "24CS0433 - KESAVAMURTHY T",
                "24CS0448 - KOWSALYA S",
                "24CS0458 - KUMARAGURU V S",
                "24CS0475 - LOGESHWARAN J",
                "24CS0502 - Madhumitha S",
                "24CS0505 - MAHAVARSHINI P",
                "24CS0517 - MEENA T",
                "24CS0518 - Meenakshi Muthuraj K",
                "24CS0553 - Mudharson Prabhu S",
                "24CS0564 - MUTHUKUMARAN K",
                "24CS0599 - Nisha Shree S",
                "24CS0603 - NISHANTHRAJAN K",
                "24CS0621 - P PHILEMON PAUL",
                "24CS0628 - Parthasarathi E",
                "24CS0640 - POOJAA S",
                "24CS0646 - POTTRI SELVAN R",
                "24CS0655 - PRAGANYA A",
                "24CS0673 - PRAVEENKUMARAN M K",
                "24CS0678 - PREMNATH S",
                "24CS0706 - R RITHIN",
                "24CS0730 - Raphael Anstev V",
                "24CS0774 - S Dhivakar",
                "24CS0808 - SAI PAVITHRA R",
                "24CS0816 - Sainika M",
                "24CS0855 - Saranraj R",
                "24CS0859 - SARAVANAN S",
                "24CS0875 - SESHADHRI D A",
                "24CS0885 - Shamuthrika SP",
                "24CS0898 - SHINE LEO A C",
                "24CS0927 - V.S.Sri Harshini",
                "24CS0965 - Swarnabala K",
                "24CS0975 - TARUN AADARSH B",
                "24CS0979 - TENIN CHRISTOPHER",
                "24CS0980 - THAHSEENA BANU M",
                "24CS0995 - Thoshini C",
                "24CS1008 - V VIDHESHKARAN",
                "24CS1032 - VIGNESH T",
                "24CS1037 - B VIJAYASHREE",
                "24CS1047 - VISHAL C B"};

        for (int i = 0; i < Folders.length; i++) {
            String FileName = "E:/CIT/CSE P/"+Folders[i].toUpperCase();
            System.out.println("------------------------------------------------------------------------");
            System.out.println(FileName);
            File folder = new File(FileName);
            boolean bFolder = folder.mkdirs();
            if(bFolder)
                System.out.println("Folder Created Successfully.."+i);
            else
                System.out.println("Folder Creation Failed.."+i);

        }
    }
}