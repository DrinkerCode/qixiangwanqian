package cn.meteorological_bigdata.utils.qxUntils;

import jakarta.servlet.http.HttpServletRequest;
/**
 * @program:RemoteIpUntil
 * @description:获取IP
 * @author:郑迁炜
 * @create:2024/2/15 12:54
 */
public final class RemoteIpUntil {
    public static String getRemoteIp(HttpServletRequest request) {
        if (request == null) {
            return "";
        } else {
            String ip = request.getHeader("x-real-ip");
            if (ip == null) {
                ip = request.getRemoteAddr();
            }

            String[] stemps = ip.split(",");
            if (stemps != null && stemps.length >= 1) {
                ip = stemps[0];
            }

            ip = ip.trim();
            if (ip.length() > 23) {
                ip = ip.substring(0, 23);
            }

            return "0:0:0:0:0:0:0:1".equals(ip) ? "127.0.0.1" : ip;
        }
    }

}
