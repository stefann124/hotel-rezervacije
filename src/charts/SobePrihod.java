package charts;
import org.knowm.xchart.CategoryChart;
import org.knowm.xchart.CategoryChartBuilder;
import org.knowm.xchart.CategorySeries.CategorySeriesRenderStyle;
import org.knowm.xchart.SwingWrapper;
import org.knowm.xchart.XYChart;
import org.knowm.xchart.XYChartBuilder;
import org.knowm.xchart.style.Styler.LegendPosition;
import org.knowm.xchart.style.markers.SeriesMarkers;

import enumi.TipSobe;
import izvjestajiLogika.SobeIzvjestaji;

import org.knowm.xchart.XChartPanel;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class SobePrihod {
	
	private CategoryChart chart;
	//make it into a singleton
	private static SobePrihod instance;
	
	public static SobePrihod getInstance() {
		if (instance == null) {
			instance = new SobePrihod();
		}
		instance = new SobePrihod(); //brz fix jer ionako treba uvijek da se update-uje
		return instance;
	}
	
	

    private SobePrihod() {
        
        LinkedHashMap<TipSobe, ArrayList<Integer>> data = SobeIzvjestaji.getInstance().vratiZaChart();
       
        LocalDate currentDate = LocalDate.now();
        String[] xData = new String[12];
        double[] xDataDouble = new double[12];
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM yyyy");

        for (int i = 0; i < 12; i++) {
            xData[i] = currentDate.minusMonths(i).format(formatter);
            xDataDouble[i] = currentDate.minusMonths(i).getMonthValue();
        }
        
        //inverse xDataDouble
        double[] xDataDoubleInverse = new double[12];
		for (int i = 0; i < 12; i++) {
			xDataDoubleInverse[i] = xDataDouble[11 - i];
		}

        
		CategoryChart chart = new CategoryChartBuilder()
                .width(1000)
                .height(400)
                .title("Monthly Earnings")
                .xAxisTitle("Month")
                .yAxisTitle("Money")
                .build();

        // Customize the chart
        this.chart = chart;
        chart.getStyler().setMarkerSize(6);
        chart.getStyler().setDefaultSeriesRenderStyle(CategorySeriesRenderStyle.Line);
        
        //chart.getStyler().setXAxisLabelRotation(270);
        chart.getStyler().setLegendPosition(LegendPosition.OutsideE);
        chart.getStyler().setAvailableSpaceFill(0);
        chart.getStyler().setOverlapped(true);
        
        List<String> xAxisKeys = Arrays.asList(xData);
        
        
        List<Date> dates = new ArrayList<Date>();
		for (int i = 0; i < xData.length; i++) {
			dates.add(new Date());
		}
        
        
		

        // Add series to the chart
        for (Map.Entry<TipSobe, ArrayList<Integer>> entry : data.entrySet()) {
            TipSobe key = entry.getKey();
            ArrayList<Integer> yDataList = entry.getValue();
            double[] yData = yDataList.stream().mapToDouble(i -> i).toArray();
            chart.addSeries(key.name(), xDataDoubleInverse, yData).setMarker(SeriesMarkers.CIRCLE);
        }
        
        //DODAJ I TOTAL PRIHOD
        ArrayList<Integer> totalPrihod = SobeIzvjestaji.getInstance().vratiTotalPrihod();
        double[] yDataTotal = totalPrihod.stream().mapToDouble(i -> i).toArray();
        chart.addSeries("Total", xDataDoubleInverse, yDataTotal).setMarker(SeriesMarkers.CIRCLE);
        
        
        
        
       
    }
    
    public CategoryChart vratiChart() {
    	return this.chart;
    }
    
}
