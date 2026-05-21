package Control;

import DAO.CdtDao;
import DTO.CdtDTO;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named
@SessionScoped
public class CdtControl implements Serializable {

    private CdtDTO currentCdt;
    private List<CdtDTO> historial;

    @Inject
    private CdtDao cdtDao;

    @PostConstruct
    public void init() {
        currentCdt = new CdtDTO();
        historial = new ArrayList<>();
    }

    public void simular() {
        cdtDao.calcularGanancia(currentCdt);
        CdtDTO clone = new CdtDTO();
        clone.setNombre(currentCdt.getNombre());
        clone.setApellidos(currentCdt.getApellidos());
        clone.setCorreo(currentCdt.getCorreo());
        clone.setTelefono(currentCdt.getTelefono());
        clone.setDias(currentCdt.getDias());
        clone.setValorInversion(currentCdt.getValorInversion());
        clone.setTasaInteres(currentCdt.getTasaInteres());
        clone.setGananciaBruta(currentCdt.getGananciaBruta());
        clone.setValorTotal(currentCdt.getValorTotal());
        
        historial.add(clone);
        
        currentCdt = new CdtDTO();
    }

    public void limpiar() {
        historial.clear();
        currentCdt = new CdtDTO();
    }

    public CdtDTO getCurrentCdt() {
        return currentCdt;
    }

    public void setCurrentCdt(CdtDTO currentCdt) {
        this.currentCdt = currentCdt;
    }

    public List<CdtDTO> getHistorial() {
        return historial;
    }

    public void setHistorial(List<CdtDTO> historial) {
        this.historial = historial;
    }
}
