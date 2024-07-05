package charts;

import org.knowm.xchart.*;
import izvjestajiLogika.RezervacijeDinamcki;
import enumi.Status;

import javax.swing.*;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;

public class RezervacijePiechart {
	
	//make it into a singleton
	private static RezervacijePiechart instance;
	private PieChart chart;
	
	public static RezervacijePiechart getInstance() {
		if (instance == null) {
			instance = new RezervacijePiechart();
		}
		return instance;
	}
	
    private RezervacijePiechart() {
        
        HashMap<Status, Integer> data = RezervacijeDinamcki.getInstance().vratiPiechart();

        
        PieChart chart = new PieChartBuilder().width(800).height(600).title("Pie Chart").build();

        
        Color[] sliceColors = new Color[]{new Color(180, 68, 50), new Color(130, 105, 120), new Color(80, 143, 160), new Color(100, 100, 100)};
        chart.getStyler().setSeriesColors(sliceColors);

        
        for (Map.Entry<Status, Integer> entry : data.entrySet()) {
            chart.addSeries(entry.getKey().name(), entry.getValue());
        }
        
        this.chart = chart;

       
    }
    
	public JPanel getPanel() {
		updateChart();
		return new XChartPanel<PieChart>(chart);
	}
	
	public void updateChart() {
		
		 
        HashMap<Status, Integer> data = RezervacijeDinamcki.getInstance().vratiPiechart();

        
        PieChart chart = new PieChartBuilder().width(800).height(600).title("Pie Chart").build();

        
        Color[] sliceColors = new Color[]{new Color(180, 68, 50), new Color(130, 105, 120), new Color(80, 143, 160),  new Color(180, 90, 50)};
        chart.getStyler().setSeriesColors(sliceColors);

        
        for (Map.Entry<Status, Integer> entry : data.entrySet()) {
            chart.addSeries(entry.getKey().name(), entry.getValue());
        }
        
        this.chart = chart;
		
	}
    
}
