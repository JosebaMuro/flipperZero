package net.bruce.m5flasher

import android.hardware.usb.UsbDevice
import android.hardware.usb.UsbManager
import com.hoho.android.usbserial.driver.CdcAcmSerialDriver
import com.hoho.android.usbserial.driver.Ch34xSerialDriver
import com.hoho.android.usbserial.driver.ProbeTable
import com.hoho.android.usbserial.driver.UsbSerialDriver
import com.hoho.android.usbserial.driver.UsbSerialPort
import com.hoho.android.usbserial.driver.UsbSerialProber

/**
 * Adapta usb-serial-for-android a la interfaz [EspLoader.SerialIo].
 */
class UsbSerialIo(private val port: UsbSerialPort) : EspLoader.SerialIo {
    private val buf = ByteArray(16 * 1024)

    override fun write(data: ByteArray) {
        port.write(data, 4000)
    }

    override fun read(timeoutMs: Int): ByteArray {
        val n = try { port.read(buf, timeoutMs.coerceIn(1, 4000)) } catch (e: Exception) { 0 }
        return if (n > 0) buf.copyOfRange(0, n) else ByteArray(0)
    }

    override fun setDtr(value: Boolean) { try { port.dtr = value } catch (e: Exception) {} }
    override fun setRts(value: Boolean) { try { port.rts = value } catch (e: Exception) {} }

    override fun purge() {
        try { port.purgeHwBuffers(true, true) } catch (e: Exception) {}
        // Vacia tambien cualquier byte pendiente de lectura.
        try { while (port.read(buf, 20) > 0) { /* descarta */ } } catch (e: Exception) {}
    }

    override fun sleep(ms: Long) { try { Thread.sleep(ms) } catch (e: InterruptedException) {} }
}

object SerialFinder {
    // VID de WCH (CH340/CH341/CH9102). El M5StickC Plus2 usa CH9102.
    const val VID_WCH = 0x1A86

    /**
     * Prober combinado: el por defecto (CP210x, FTDI, CH34x, CDC/ACM) mas un
     * mapeo explicito del CH9102 del M5StickC Plus2 como CDC/ACM, que es como
     * se comporta en Android.
     */
    private fun prober(): UsbSerialProber {
        val table: ProbeTable = UsbSerialProber.getDefaultProbeTable()
        // CH9102 (y variantes) del StickC: tratarlos como CDC/ACM.
        table.addProduct(VID_WCH, 0x55D4, CdcAcmSerialDriver::class.java)
        table.addProduct(VID_WCH, 0x55D3, CdcAcmSerialDriver::class.java)
        table.addProduct(VID_WCH, 0x55D2, CdcAcmSerialDriver::class.java)
        // CH340/CH341 por si acaso.
        table.addProduct(VID_WCH, 0x7523, Ch34xSerialDriver::class.java)
        table.addProduct(VID_WCH, 0x5523, Ch34xSerialDriver::class.java)
        return UsbSerialProber(table)
    }

    fun findDrivers(manager: UsbManager): List<UsbSerialDriver> {
        val found = prober().findAllDrivers(manager)
        if (found.isNotEmpty()) return found
        // Ultimo recurso: cualquier dispositivo WCH como CDC/ACM.
        val list = ArrayList<UsbSerialDriver>()
        for (dev in manager.deviceList.values) {
            if (dev.vendorId == VID_WCH) list.add(CdcAcmSerialDriver(dev))
        }
        return list
    }

    fun firstDevice(manager: UsbManager): UsbDevice? =
        findDrivers(manager).firstOrNull()?.device ?: manager.deviceList.values.firstOrNull()
}
