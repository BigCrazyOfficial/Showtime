package io.github.bigcrazyofficial.showtime.client.entity;

import io.github.bigcrazyofficial.showtime.Showtime;
import io.github.bigcrazyofficial.showtime.entity.ShowtimeBallEntity;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.ArrowRenderState;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import com.mojang.math.Axis;


public class ShowtimeBallRenderer extends EntityRenderer<ShowtimeBallEntity, ArrowRenderState> {
    private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(Showtime.MOD_ID,"textures/entity/showtime_ball.png");
    private final ShowtimeBallModel model;

    public ShowtimeBallRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model =  new ShowtimeBallModel(context.bakeLayer(ShowtimeBallModel.BALL));
    }

    @Override
    public void submit(final ArrowRenderState state,
                       final PoseStack poseStack,
                       final SubmitNodeCollector submitNodeCollector,
                       final CameraRenderState camera) {
        poseStack.pushPose();
        poseStack.translate(0f, 0.2f, 0f);
        poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(state.ageInTicks, state.yRot, state.yRot + 8)));
        poseStack.mulPose(Axis.XP.rotationDegrees(Mth.lerp(state.ageInTicks, state.xRot, state.xRot + 8)));
        poseStack.scale(0.75f, 0.75f, 0.75f);
        submitNodeCollector.submitModel(this.model, state, poseStack, TEXTURE, state.lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor, null);
        poseStack.popPose();
        super.submit(state, poseStack, submitNodeCollector, camera);
    }
    @Override
    public ArrowRenderState createRenderState() {
        return new ArrowRenderState();
    }


}
