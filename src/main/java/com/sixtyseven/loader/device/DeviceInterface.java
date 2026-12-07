package com.sixtyseven.loader.device;

public interface DeviceInterface extends AutoCloseable {
   String publicKey();

   byte[] sign(byte[] var1) throws Exception;

   @Override
   default void close() throws Exception {
   }
}
