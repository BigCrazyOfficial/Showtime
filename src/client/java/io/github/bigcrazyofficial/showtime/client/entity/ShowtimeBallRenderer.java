package io.github.bigcrazyofficial.showtime.client.entity;

import io.github.bigcrazyofficial.showtime.Showtime;
import io.github.bigcrazyofficial.showtime.entity.ShowtimeBallEntity;
import net.minecraft.client.renderer.texture.OverlayTexture;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.ArrowRenderState;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import com.mojang.math.Axis;


public class ShowtimeBallRenderer extends EntityRenderer<ShowtimeBallEntity, ArrowRenderState> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Showtime.MOD_ID,"textures/entity/showtime_ball.png");
    private final ShowtimeBallModel model;

    public ShowtimeBallRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model =  new ShowtimeBallModel(context.bakeLayer(ShowtimeBallModel.BALL));
    }

    @Override
    public void render(ArrowRenderState state,
                       PoseStack matrices,
                       MultiBufferSource vertexConsumers,
                       int light) {
        matrices.pushPose();
        VertexConsumer vertexConsumer = vertexConsumers.getBuffer(this.model.renderType(TEXTURE));
        matrices.translate(0f, 0.2f, 0f);
        matrices.mulPose(Axis.YP.rotationDegrees(Mth.lerp(state.ageInTicks, state.yRot, state.yRot + 8)));
        matrices.mulPose(Axis.XP.rotationDegrees(Mth.lerp(state.ageInTicks, state.xRot, state.xRot + 8)));
        matrices.scale(0.75f, 0.75f, 0.75f);
        this.model.renderToBuffer(matrices, vertexConsumer, light, OverlayTexture.NO_OVERLAY);
        matrices.popPose();
        super.render(state, matrices, vertexConsumers, light);
    }
    @Override
    public ArrowRenderState createRenderState() {
        return new ArrowRenderState();
    }

}
