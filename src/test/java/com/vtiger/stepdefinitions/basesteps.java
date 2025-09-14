package com.vtiger.stepdefinitions;

import com.aventstack.extentreports.reporter.ExtentReporter;
import com.codoid.products.fillo.Connection;
import com.codoid.products.fillo.Fillo;
import com.codoid.products.fillo.Recordset;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

import java.io.FileInputStream;
import java.text.DateFormat;
import java.text.FieldPosition;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.*;

public class basesteps {
    public static Properties prop;
    public static WebDriver driver;
    public static Map<String,Map<String,String>> dt;
public  static String TCName;
    public void initiation() {
  if(dt== null) {
      ReadExcel();
  }
        if (prop == null) {
            readproperties();
        }
        if (driver == null) {
            launchApplication();
        }

    }

    public void launchApplication() {
        if (prop.getProperty("browser").equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } else if (prop.getProperty("browser").equalsIgnoreCase("firefox")) {
            driver = new ChromeDriver();
        } else if (prop.getProperty("browser").equalsIgnoreCase("headless")) {
            ChromeOptions options = new ChromeOptions();
            driver = new ChromeDriver(options);
        } else if (prop.getProperty("browser").equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();


        }
        driver.get(prop.getProperty("Appurl"));
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Integer.parseInt(prop.getProperty("globalwait"))));


    }


    public void readproperties() {
        try {
            prop = new Properties();
            FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "/src/test/resources/config.properties");
            prop.load(fis);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        //Apache POI excel and xlsx
        // fillo
    }

    public void ReadExcel() {
        try {
            Fillo fillo = new Fillo();
            Connection connection = fillo.getConnection(System.getProperty("user.dir")+ "/src/test/resources/TestData/Data.xlsx");
            String strQuery = "Select * from sheet1";
            Recordset recordset = connection.executeQuery(strQuery);
int row = recordset.getCount();
List<String> ls = recordset.getFieldNames();
int col = ls.size();
        dt = new HashMap<>();

            while (recordset.next()) {
                Map<String, String> rowdata = new HashMap<>();
                for(int j=1; j<col; j++)
                {
                    String colname = ls.get(j);
                    String colvalue = recordset.getField(ls.get(j));

                    rowdata.put(colname, colvalue);
                    
                }
                dt.put(recordset.getField("TCName"), rowdata);


            }

            recordset.close();
            connection.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void createExtentReport()
    {

        Date d = new Date();
        DateFormat ft = new SimpleDateFormat("ddMMyyyyhhmmss");
        String filename = ft.format(d);
        ExtentReporter htmlReporter = new ExtentReporter() {

        }


    }

}

