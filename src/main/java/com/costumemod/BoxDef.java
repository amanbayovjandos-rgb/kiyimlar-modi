package com.costumemod;

public final class BoxDef {
    public final int slot, part, u, v, w, h, d;
    public final float x, y, z, infl, rpx, rpy, rpz, rx, ry, rz;

    public BoxDef(int slot, int part, int u, int v, float x, float y, float z, int w, int h, int d,
                  float infl, float rpx, float rpy, float rpz, float rx, float ry, float rz) {
        this.slot = slot; this.part = part; this.u = u; this.v = v;
        this.x = x; this.y = y; this.z = z; this.w = w; this.h = h; this.d = d;
        this.infl = infl; this.rpx = rpx; this.rpy = rpy; this.rpz = rpz;
        this.rx = rx; this.ry = ry; this.rz = rz;
    }
}
