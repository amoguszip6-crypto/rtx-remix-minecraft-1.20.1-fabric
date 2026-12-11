/*
 * SPDX-FileCopyrightText: Copyright (c) 2026 NVIDIA CORPORATION & AFFILIATES. All rights reserved.
 * SPDX-License-Identifier: Apache-2.0
 */
package com.nvidia.rtxremix.minecraft.block;

/** Transport-independent control edit from an open Copper Beacon screen. */
public record CopperBeaconUpdatePayload(int syncId, Field field, float value) {
    public enum Field {
        INTENSITY, CONE_ANGLE, REDSTONE_CONTROLLED, YAW_POSITION, YAW_MODE,
        YAW_ROTATION_SPEED, YAW_MINIMUM_OFFSET, YAW_MAXIMUM_OFFSET,
        YAW_CYCLE_SECONDS, YAW_PATROL_SECONDS, PITCH_POSITION, PITCH_MODE,
        PITCH_ROTATION_SPEED, PITCH_MINIMUM_OFFSET, PITCH_MAXIMUM_OFFSET,
        PITCH_CYCLE_SECONDS, PITCH_PATROL_SECONDS, SATURATION;

        public static Field byId(int id) {
            Field[] values = values();
            return id >= 0 && id < values.length ? values[id] : INTENSITY;
        }
    }
}
