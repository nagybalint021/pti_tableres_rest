package nb.sb_tableres_rest.dto;

import java.util.List;

public class AvailableTimeResponseDTO {
    private List<Integer> timeList;

    public AvailableTimeResponseDTO(List<Integer> timeList) {
        this.timeList = timeList;
    }

    public List<Integer> getTimeList() {
        return timeList;
    }

    public void setTimeList(List<Integer> timeList) {
        this.timeList = timeList;
    }
}
