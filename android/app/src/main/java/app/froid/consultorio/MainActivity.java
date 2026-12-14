package app.froid.consultorio;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        // Si la app se abrió desde "Compartir" (por ejemplo, un audio de la Grabadora),
        // se entrega ese archivo a la app también en el primer arranque.
        Intent intent = getIntent();
        if (savedInstanceState == null && intent != null && bridge != null) {
            String action = intent.getAction();
            if (Intent.ACTION_SEND.equals(action) || Intent.ACTION_SEND_MULTIPLE.equals(action)) {
                bridge.onNewIntent(intent);
            }
        }
    }
}
