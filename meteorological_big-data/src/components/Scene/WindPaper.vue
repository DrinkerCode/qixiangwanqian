<template>
    <div :id="props.containerId" ref="canvasContainer" style="position: relative; width: 100%; height: 100%"></div>
  </template>
  
  <script setup lang="ts">
      import * as THREE from 'three';
      import { onMounted, ref,defineProps,onBeforeUnmount} from 'vue';
      onBeforeUnmount(() => {
  // 1. 清理场景
  while (scene.children.length > 0) {
    const child = scene.children[0];

    // 移除场景中的子对象并尝试清理其资源
    scene.remove(child);
    if (geometry) geometry.dispose();
    if (material) {
      if (Array.isArray(material)) {
        material.dispose();
      } else {
        material.dispose();
      }
    }
  }

  // 2. 清理纹理资源
  if (texture) texture.dispose();

  // 3. 清理渲染器
  renderer.dispose();
  
});
      interface Props {
        imageUrl: string;
        containerId: string;
      }
      const props = defineProps<Props>();
      // Create scene
      const scene = new THREE.Scene();
      const canvasContainer = ref<HTMLDivElement | null>(null);
      const widthCanvas = ref(0);
      const heightCanvas = ref(0);
      const camera = new THREE.PerspectiveCamera(75, window.innerWidth / window.innerHeight, 0.1, 1000);
      const renderer = new THREE.WebGLRenderer({ alpha: true });
      const geometry = new THREE.PlaneGeometry(2, 3, 32, 32); // Increase segment count for better deformation
      const loader = new THREE.TextureLoader();
      const texture = loader.load(props.imageUrl); // Change this to your image URL
      const material = new THREE.MeshBasicMaterial({ map: texture, side: THREE.DoubleSide });
      const poster = new THREE.Mesh(geometry, material);
        // Wave parameters
      const waveFrequency = 3; // Frequency of the wave
      const waveAmplitude = 0.12; // Amplitude of the wave
        // Store original vertex positions
      const originalVertices = geometry.attributes.position.clone();
  onMounted(() => {
    init();
    // await nextTick();
  if (!canvasContainer.value){console.log("canvasContainer is null"); return;} 
  widthCanvas.value = canvasContainer.value.clientWidth;
  // console.log("widthCanvas.value",widthCanvas.value);
  // console.log("heightCanvas.value",heightCanvas.value);
  heightCanvas.value = canvasContainer.value.clientHeight;
  canvasContainer.value.appendChild(renderer.domElement);
  renderer.setSize(widthCanvas.value, heightCanvas.value);
    poster.scale.set(6,2.2,999);
    scene.add(poster);
    animate();
  });
      function init() {
        scene.background =null;
        // Create camera
        camera.position.z = 5;
        // Create renderer
        renderer.setSize(window.innerWidth, window.innerHeight);

      }
      function animate() {
            requestAnimationFrame(animate);

            // Calculate wave displacement for each vertex
            const vertices = geometry.attributes.position.array;
            for (let i = 0; i < vertices.length; i += 3) {
                // Get original vertex position
                const x = originalVertices.array[i];
                const y = originalVertices.array[i + 1];
                const z = originalVertices.array[i + 2];
                
                // Calculate wave displacement using sine function along diagonal direction
                const waveDisplacement = Math.sin((x + z) * waveFrequency + Date.now() * 0.001) * waveAmplitude;
                
                // Apply displacement to vertex position
                vertices[i + 1] = y + waveDisplacement;
            }
            geometry.attributes.position.needsUpdate = true;

            renderer.render(scene, camera);
        }



  </script>
  
  <style scoped>
  /* 在这里添加样式 */
  #canvasContainer {
    width: 100%;
    height: 100%;
    position: absolute;
    /* top: 5%; */
    /* left: 5%; */
    background-color: red;
  }
  canvas {
    width: 100%;
    height: 100%;
    position: absolute;
    top: 0%;
    left: 0%;
  }
  </style>
  