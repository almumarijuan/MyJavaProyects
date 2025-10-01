package es.upm.aled.lab1.measurements;

/**
 * Filter that extracts the specified period from an EEGModel.
 * 
 * @author mmiguel, rgarciacarmona
 *
 */
public class FilterExtractPeriod implements Filter {
	
	private int max;
	private int min;

	/**
	 * Builds the Filter from the [min, max] range defining the period that needs to
	 * be extracted. min and max are the indexes of the first and last measurements
	 * of the array obtained by calling the getMeasurements() method of EEGModel,
	 * and represent the starting and ending point of the period to be extracted.
	 * Both indexes are included and max-min must be less than the length of the
	 * Measurements array of the EGG Model.
	 * 
	 * @param min Start of the period to be extracted.
	 * @param max End of the period to be extracted.
	 */
	public FilterExtractPeriod(int min, int max) {
		this.max= max;
		this.min=min;
		
	}

	public EEGModel applyFilter(EEGModel eeg) {
		Measurement[] measures = eeg.getMeasurements();
		Measurement[] filteredMeasurements = new Measurement[max-min+1];
		if(this.max> measures.length || this.min<0) {
			System.out.println("Los límites definidos no son válidos");
		}else {
			for(int j=0; j<max-min+1;j++) {
				for(int i=this.min; i<= this.max; i++) {
					filteredMeasurements[j]=measures[i];
				}
			}
			
		}
		EEGModel result = new EEGModel(filteredMeasurements);
		return result;
	}
}
