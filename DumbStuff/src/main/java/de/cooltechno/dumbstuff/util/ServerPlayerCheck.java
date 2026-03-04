package de.cooltechno.dumbstuff.util;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class ServerPlayerCheck {
    public void ServPCheck(String Server, Player player){
        String host = Server;
        int port = 25565;

        try (
                Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress(host, port), 3000);
            socket.setSoTimeout(3000);

            DataOutputStream out = new DataOutputStream(socket.getOutputStream());
            DataInputStream in = new DataInputStream(socket.getInputStream());

            ByteArrayOutputStream handshake = new ByteArrayOutputStream();
            DataOutputStream handshakeOut = new DataOutputStream(handshake);
            writeVarInt(handshakeOut, 0x00);
            writeVarInt(handshakeOut, 760);
            writeVarInt(handshakeOut, host.length());
            handshakeOut.writeBytes(host);
            handshakeOut.writeShort(port);
            writeVarInt(handshakeOut, 1);

            out.write(handshake.toByteArray());
            out.flush();

            out.writeByte(0x01);
            out.writeByte(0x00);
            out.flush();

            int packetId = readVarInt(in);
            if (packetId != 0x00) throw new IOException("Invalid packet ID");

            int jsonLength = readVarInt(in);
            byte[] jsonData = new byte[jsonLength];
            in.readFully(jsonData);
            String json = new String(jsonData, StandardCharsets.UTF_8);

            player.sendMessage("Server Status JSON:");
            player.sendMessage(json);

            parseSimpleInfo(json,player);

        } catch (IOException e) {
            player.sendMessage("Ping failed: " + e.getMessage());
        }
    }

    private static void parseSimpleInfo(String json, Player player) {
        String online = json.replaceAll(".*\"online\":(\\d+).*", "$1");
        String max = json.replaceAll(".*\"max\":(\\d+).*", "$1");
        player.sendMessage("\nPlayers online: " + online + "/" + max);

        if (json.contains("\"sample\"")) {
            System.out.println("Sample players:");
            String[] players = json.split("\"name\":\"");
            for (int i = 1; i < players.length; i++) {
                String name = players[i].split("\"")[0];
                player.sendMessage(" - " + name);
            }
        } else {
            player.sendMessage("No sample players listed.");
        }
    }


    private static void writeVarInt(DataOutputStream out, int value) throws IOException {
        while (true) {
            if ((value & ~0x7F) == 0) {
                out.writeByte(value);
                return;
            }
            out.writeByte((value & 0x7F) | 0x80);
            value >>>= 7;
        }
    }

    private static int readVarInt(DataInputStream in) throws IOException {
        int numRead = 0;
        int result = 0;
        byte read;
        do {
            read = in.readByte();
            int value = (read & 0x7F);
            result |= (value << (7 * numRead));

            numRead++;
            if (numRead > 5) throw new IOException("VarInt too big");
        } while ((read & 0x80) != 0);

        return result;
    }

}
