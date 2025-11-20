package vezerlo;

import modell.HarcModell;

public class HarcVezerlo {

    private HarcModell model;

    public HarcVezerlo(HarcModell model) {
        this.model = model;
    }

    public void lep() {
        model.lep();
    }
}
