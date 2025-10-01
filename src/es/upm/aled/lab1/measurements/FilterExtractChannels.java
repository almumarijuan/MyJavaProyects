package es.upm.aled.lab1.measurements;

/**
 * Filter that extracts the specified channels from an EEGModel.
 * 
 * @author mmiguel, rgarciacarmona
 *
 */
public class FilterExtractChannels implements Filter {
	
	private int[] validChannels;

	/**
	 * Builds the Filter. The use from an array of valid channels.
	 * 
	 * @param validChannels The channel numbers to be extracted, starting from 0.
	 */
	public FilterExtractChannels(int[] validChannels) {
		this.validChannels = validChannels;
	}

	public EEGModel applyFilter(EEGModel eeg) {
		Measurement[] measures = eeg.getMeasurements();
		int numMedidas = measures.length;
		Measurement[] filteredMeasurements = new Measurement[numMedidas];
		
		float[] newChannels = new float[validChannels.length];
		for(int j =0; j<measures.length;j++) { //entras en la medida j
			for(int i =0; i< validChannels.length;i++) { //entras en los canales que nos interesan de validChannels 
				newChannels[i] = measures[i].getChannel(validChannels[i]);//y te quedas con los valores, que los metes en otra variable
			}
			filteredMeasurements[j] = new Measurement(newChannels);
		}
		
		EEGModel result = new EEGModel(filteredMeasurements);
		return result;
	}

}
