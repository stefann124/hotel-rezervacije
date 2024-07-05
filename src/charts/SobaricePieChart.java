package charts;

import org.knowm.xchart.PieChart;
import org.knowm.xchart.PieChartBuilder;
import org.knowm.xchart.SwingWrapper;
import org.knowm.xchart.XChartPanel;
import org.knowm.xchart.style.Styler.LegendPosition;

import izvjestajiLogika.SobariceIzvjestaji;
import entiteti.Sobarica;

import java.time.LocalDate;
import java.util.LinkedHashMap;

import javax.swing.JPanel;

public class SobaricePieChart {
	
	private JPanel ovajPanel;

    public SobaricePieChart() {
        
        PieChart chart = new PieChartBuilder().width(700).height(600).title("Sobarice Workload").build();

       
        LocalDate datumOd = LocalDate.now().minusMonths(1);
        LocalDate datumDo = LocalDate.now();
        LinkedHashMap<Sobarica, Integer> data = SobariceIzvjestaji.getInstance().vratiPotpunuListu(datumOd, datumDo);
        chart.getStyler().setLegendPosition(LegendPosition.OutsideE);
        
        // Add series to the chart
        for (Sobarica sobarica : data.keySet()) {
            String seriesName = sobarica.getIme() + " " + sobarica.getPrezime();
            Number seriesValue = data.get(sobarica);
            chart.addSeries(seriesName, seriesValue);
        }

        
        
        this.ovajPanel = new XChartPanel<PieChart>(chart);
    }
    
	public JPanel getPanel() {
		return ovajPanel;
	}
}
